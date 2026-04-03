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
	/*
	 * FETCH THE SINGAL DEPARTMENT BY DEPARTMENT ID AND COMPANY ID
	 */
	@Override
	public Asset getSingleAsset(String assetId,String loginId) {
		Optional<Asset> AssetOp=assetRepository.findByAssetIdAndLoginId
	(assetId,loginId);
	if(AssetOp.isEmpty()) {
		throw new NoSuchElementException("Asset Records Can Not Exist !");
	}
	else {
		return AssetOp.get();
		
	}

	}
	/*
	 * FETCH ALL DESIGNATION BY COMPANY ID
	 */

	@Override
	public List<Asset> getAllAssetByLoginId(String loginId){
		List<Asset> entity=assetRepository.findAllByLoginId(loginId);
		return entity;
		
	}
	 /* ================= FETCH ALL ================= */
	/* ================= FETCH ALL ================= */
	@Override
	public List<Asset> fetchAllAsset() {

	    List<Asset> assets = assetRepository.findAll();

	    if (assets.isEmpty()) {
	        throw new NoSuchElementException("No Asset Records Found!");
	    }

	    return assets;
	}
	/*
	 * SAVE MULTIPAL DESIGNATION AT ONE TIME AND CREATE A EACH DESIGNATION ID AUTOMATICALLY 
	 * BY DES,CURRENT YEAR AND NUMBER FOR EXAMPLE DES/2026/001
	 */
	@Override
	public SaveAssetResponse saveAllAsset(List<Asset> assets) {

	    String prefix = "AST";
	    int currentYear = Year.now().getValue();
	    String idPrefix = prefix + "/" + currentYear + "/";

	    List<Asset> saveToAsset = new ArrayList<>();
	    List<String> duplicateMessages = new ArrayList<>();

	    List<String> existingIds =
	            assetRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

	    int nextNumber = 1;

	    if (!existingIds.isEmpty()) {
	        String latestId = existingIds.get(0);   // AST/2026/001
	        String[] parts = latestId.split("/");

	        if (parts.length == 3) {
	            try {
	                nextNumber = Integer.parseInt(parts[2]) + 1;
	            } catch (NumberFormatException e) {
	                nextNumber = 1;
	            }
	        }
	    }

	    /* ===== GENERATE IDS + DUPLICATE CHECK ===== */
	    for (Asset d : assets) {

	        Optional<Asset> exists = assetRepository.checkDuplicateRecords(
	                d.getAssetSerialNumber(),
	                d.getAssetMacNumber(),
	                d.getAssetIpAddress(),
	                d.getLoginId()
	        );

	        if (exists.isPresent()) {
	            duplicateMessages.add("Asset already exists: " + d.getAssetName());
	            continue;
	        }

	        String formattedNumber = String.format("%03d", nextNumber++);
	        d.setAssetId(idPrefix + formattedNumber);

	        d.setAssetCreatedDate(LocalDate.now());

	        saveToAsset.add(d);
	    }


	     List<Asset> saved = assetRepository.saveAll(saveToAsset);
	    SaveAssetResponse response = new SaveAssetResponse();
	    response.setSavedAssets(saved);
	    response.setDuplicateMessages(duplicateMessages);
	    return response;
	}

	/*
	 * UPDATE SINGAL department BY department ID AND COMPANY ID
	 */

    /* ================= UPDATE ================= */
    @Override
    public Asset update(String assetId, Asset asset, String loginId) {

        Asset db = assetRepository.findByAssetIdAndLoginId(assetId, loginId)
                .orElseThrow(() -> new NoSuchElementException("Asset Not Found!"));

        /* ========= CORE ========= */
        db.setAssetCode(asset.getAssetCode());
        db.setAssetType(asset.getAssetType());
        db.setAssetModel(asset.getAssetModel());
        db.setAssetName(asset.getAssetName());
        db.setAssetSerialNumber(asset.getAssetSerialNumber());
        db.setAssetMacNumber(asset.getAssetMacNumber());
        db.setAssetIpAddress(asset.getAssetIpAddress());

        /* ========= WARRANTY ========= */
        db.setAssetWarrantyApplicable(asset.getAssetWarrantyApplicable());
        db.setAssetWarrantyStartDate(asset.getAssetWarrantyStartDate());
        db.setAssetWarrantyEndDate(asset.getAssetWarrantyEndDate());

        /* ========= AMC ========= */
        db.setAssetAmcApplicable(asset.getAssetAmcApplicable());
        db.setAssetAmcStartDate(asset.getAssetAmcStartDate());
        db.setAssetAmcEndDate(asset.getAssetAmcEndDate());

        /* ========= STATUS ========= */
        db.setAssetStatus(asset.getAssetStatus());
        db.setAssetWorkingStatus(asset.getAssetWorkingStatus());

        /* ========= META ========= */
        db.setAssetUpdatedDate(LocalDate.now());

        return assetRepository.save(db);
    }
//	/*
//	 * DELETE SINGAL DESIGNATION BY DESIGNATION ID AND COMPANY ID
//	 */
//	@Override
//	public boolean delete(String assetId, String loginId) {
//		Optional<Asset> assetdb = assetRepository.findByAssetIdAndLoginId(assetId,loginId);
//		if(assetdb.isEmpty()) {
//			throw new NoSuchElementException("Asset Records Do Not Exist!");
//		}
//		else {
//			assetRepository.delete(assetdb.get());
//			return true;
//		}
//	}

	/*
	 * DELETE MULTIPAL DESIGNATION AT ONE TIME BY DESIGNATION ID LIST
	 */
	@Override
	public boolean multipleDelete(List<String> assetIds) {
		assetRepository.deleteAllById(assetIds);
		return true;
	}
	


}
