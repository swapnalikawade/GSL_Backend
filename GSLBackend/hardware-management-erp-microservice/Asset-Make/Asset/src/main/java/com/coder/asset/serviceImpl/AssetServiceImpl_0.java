/*
**************************************************************************************
* Program Name  : AssetServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To implement business logic for Asset Master module.
*
* Description   : This service class handles Asset creation, validation,
*                 auto ID generation (AST/2026/001), duplicate checking,
*                 update and delete operations.
*
* Called From   : AssetController
* Calls         : AssetRepository
**************************************************************************************
*/

package com.coder.asset.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.asset.model.Asset;
import com.coder.asset.model.SaveAssetResponse;
import com.coder.asset.repository.AssetRepository;
import com.coder.asset.service.AssetService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AssetServiceImpl implements AssetService{

	@Autowired
	private final AssetRepository assetRepository;
	
	/* FETCH THE SINGAL ASSET BY ASSET ID */
	@Override
	public Asset getSingleAsset(String assetId) {
		Optional<Asset> AssetOp=assetRepository.findById(assetId);
		if(AssetOp.isEmpty()) {
			throw new NoSuchElementException("Asset Records Can Not Exist !");
		}
		else {
			return AssetOp.get();
			
		}
    }
	
	/* FETCH ALL ASSET  */
	@Override
	public List<Asset> fetchAllAsset(){
		return assetRepository.findAll();
	}
	
	/* FETCH ALL ASSET BY LOGIN ID */
	@Override
	public List<Asset> getAllAssetByLoginId(String loginId){
		List<Asset> entity=assetRepository.findAllByLoginId(loginId);
		return entity;
	}

	/*
	 * SAVE MULTIPAL DESIGNATION AT ONE TIME AND CREATE A EACH DESIGNATION ID AUTOMATICALLY 
	 * BY DES,CURRENT YEAR AND NUMBER FOR EXAMPLE DES/2026/001
	 */

	@Override
	public SaveAssetResponse saveAllAsset(List<Asset> assets)
	 {
		String prefix="ASSET";
		int currentYear=Year.now().getValue();
		String idPrefix=prefix +"/" +currentYear+"/";
		List<Asset> saveToAsset =new ArrayList<>();
		List<String> dublicateMessages = new ArrayList<>();
		List<String> existingIds =
		        assetRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));
		int nextNumber=1;
		if (!existingIds.isEmpty()) {
		    String latestId = existingIds.get(0);   // DEP/2026/001
		    String[] parts = latestId.split("/");

		    if (parts.length == 3) {
		        try {
		            nextNumber = Integer.parseInt(parts[2]) + 1;
		        } catch (NumberFormatException e) {
		            nextNumber = 1;
		        }
		    }
		}

		
		//generate IDS safely Using Increment
	    for (Asset d : assets) {
	    	   Optional<Asset> exists =
	                   assetRepository.checkDuplicateRecords(
	                           d.getAssetName(),d.getAssetCreatedDate(), d.getLoginId());
	    	if(exists.isPresent()) {
	    		dublicateMessages.add("Already create the "+ d.getAssetName() + " Asset.");
	    		continue;
	    	}
	        String formattedNumber = String.format("%03d", nextNumber++);
	        d.setAssetId(idPrefix + formattedNumber);
	        saveToAsset.add(d);
	    }

	    List<Asset> saved = assetRepository.saveAll(saveToAsset);
	    SaveAssetResponse response = new SaveAssetResponse();
	    response.setSaveAsset(saved);
	    response.setDublicateMessages(dublicateMessages);
	    return response;
	}

	/*
	 * UPDATE SINGAL ASSET BY ASSET ID
	 */
	@Override
	public Asset update(String assetId, Asset asset) {

	    Optional<Asset> assetOp = assetRepository.findById(assetId);

	    if (assetOp.isEmpty()) {
	        throw new NoSuchElementException("Asset Records Do Not Exist!");
	    } 
	    else {

	        Asset assetDb = assetOp.get();

	        /* ========= ASSET CORE ========= */
	        assetDb.setAssetCode(asset.getAssetCode());
	        assetDb.setAssetType(asset.getAssetType());
	        assetDb.setAssetModel(asset.getAssetModel());
	        assetDb.setAssetName(asset.getAssetName());
	        assetDb.setAssetserialNumber(asset.getAssetserialNumber());
	        assetDb.setAssetmacNumber(asset.getAssetmacNumber());
	        assetDb.setAssetipAddress(asset.getAssetipAddress());

	        /* ========= WARRANTY ========= */

	        assetDb.setAssetwarrantyApplicable(asset.getAssetwarrantyApplicable());
	        assetDb.setAssetwarrantyStartDate(asset.getAssetwarrantyStartDate());
	        assetDb.setAssetwarrantyEndDate(asset.getAssetwarrantyEndDate());

	        /* ========= AMC ========= */

	        assetDb.setAssetamcApplicable(asset.getAssetamcApplicable());
	        assetDb.setAssetamcStartDate(asset.getAssetamcStartDate());
	        assetDb.setAssetamcEndDate(asset.getAssetamcEndDate());

	        /* ========= STATUS ========= */

	        assetDb.setAssetStatus(asset.getAssetStatus());
	        assetDb.setAssetworkingStatus(asset.getAssetworkingStatus());

	        /* ========= META ========= */

	        assetDb.setAssetUpdatedDate(LocalDate.now());
	        assetDb.setLoginId(asset.getLoginId());

	        return assetRepository.saveAndFlush(assetDb);
	    }
	}

	/*
	 * DELETE MULTIPAL DESIGNATION AT ONE TIME BY DESIGNATION ID LIST
	 */
	@Override
	public boolean multipalDelete(List<String> assetIds) {
		assetRepository.deleteAllById(assetIds);
		return true;
	}
	


}
