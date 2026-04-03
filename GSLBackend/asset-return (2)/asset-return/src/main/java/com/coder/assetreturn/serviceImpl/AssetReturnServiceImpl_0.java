/*
**************************************************************************************
* Program Name  : AssetReturnServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To implement business logic for Asset Return module including
*                 fetching single and multiple asset return records login-wise,
*                 saving multiple asset return entries with auto-generated Return IDs,
*                 validating duplicate records, updating existing records and
*                 deleting asset return records.
*
* Fields        : assetReturnRepository
*
* Functions     : getSingleAssetReturn(),
*                 getAllAssetReturnsByLoginId(),
*                 saveAllAssetReturns(),
*                 update(),
*                 delete(),
*                 multipleDelete()
*
* Called From   : AssetReturnController
* Beans Accessed: AssetReturn (Entity), SaveToAssetReturnResponse (DTO),
*                 AssetReturnRepository (Repository)
**************************************************************************************
*/
package com.coder.assetreturn.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.assetreturn.model.AssetReturn;
import com.coder.assetreturn.model.SaveToAssetReturnResponse;
import com.coder.assetreturn.repository.AssetReturnRepository;
import com.coder.assetreturn.service.AssetReturnService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetReturnServiceImpl implements AssetReturnService {

    @Autowired
    private final AssetReturnRepository assetReturnRepository;

    /*
     * FETCH SINGLE AssetReturn BY Return Entry ID AND Login ID
     */
    @Override
    public AssetReturn getSingleAssetReturn(String assetreturnEntryId, String loginId) {
        Optional<AssetReturn> assetReturnOp =
                assetReturnRepository.findByAssetreturnEntryIdAndLoginId(assetreturnEntryId, loginId);

        if (assetReturnOp.isEmpty()) {
            throw new NoSuchElementException("Asset Return record does not exist!");
        }
        return assetReturnOp.get();
    }
    /* FETCH all Asset Allocation records from database
    */
   @Override
	public List<AssetReturn> fetchAllAssetReturn() {
		// TODO Auto-generated method stub
		return  assetReturnRepository.findAll();
	}

    /*
     * FETCH ALL AssetReturns BY Login ID
     */
    @Override
    public List<AssetReturn> getAllAssetReturnsByLoginId(String loginId) {
        return assetReturnRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE AssetReturns AT ONE TIME AND AUTO-GENERATE Return Entry ID
     * Example: RET/2026/001
     */
    @Override
    public SaveToAssetReturnResponse saveAllAssetReturns(List<AssetReturn> assetReturns) {

        String prefix = "RET";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetReturn> savedAssetReturns = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetReturnRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // RET/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetReturn r : assetReturns) {

            Optional<AssetReturn> exists =
                    assetReturnRepository.checkDuplicateRecords(
                            r.getAllocationId(),
                            r.getAssetreturnDate(),
                            r.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Asset return already exists for Allocation ID " + r.getAllocationId()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            r.setAssetreturnEntryId(idPrefix + formattedNumber);

            savedAssetReturns.add(r);
        }

        List<AssetReturn> saved = assetReturnRepository.saveAll(savedAssetReturns);

        SaveToAssetReturnResponse response = new SaveToAssetReturnResponse();
        response.setSavedAssetReturns(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE AssetReturn BY Return Entry ID AND Login ID
     */
    @Override
    public AssetReturn update(String assetreturnEntryId, AssetReturn assetReturn, String loginId) {

        Optional<AssetReturn> assetReturnOp =
                assetReturnRepository.findByAssetreturnEntryIdAndLoginId(assetreturnEntryId, loginId);

        if (assetReturnOp.isEmpty()) {
            throw new NoSuchElementException("Asset Return record does not exist!");
        }

        AssetReturn db = assetReturnOp.get();

        db.setAssetreturnDate(assetReturn.getAssetreturnDate());
        db.setAssetreturnType(assetReturn.getAssetreturnType());
        db.setAssetreturnStatus(assetReturn.getAssetreturnStatus());

        db.setAllocationId(assetReturn.getAllocationId());
        db.setAllocationDate(assetReturn.getAllocationDate());
        db.setAllocationLocation(assetReturn.getAllocationLocation());

        db.setAssetId(assetReturn.getAssetId());
        db.setAssetName(assetReturn.getAssetName());
        db.setAssetType(assetReturn.getAssetType());
        db.setAssetMake(assetReturn.getAssetMake());
        db.setAssetModel(assetReturn.getAssetModel());
        db.setSerialNumber(assetReturn.getSerialNumber());

        db.setReturnedBy(assetReturn.getReturnedBy());
        db.setDepartment(assetReturn.getDepartment());

        db.setAssetConditionOnReturn(assetReturn.getAssetConditionOnReturn());
        db.setWorkingStatus(assetReturn.getWorkingStatus());
        db.setInspectionDate(assetReturn.getInspectionDate());
        db.setAmcStatus(assetReturn.getAmcStatus());
        db.setStoreLocation(assetReturn.getStoreLocation());

        db.setRecordStatus(assetReturn.getRecordStatus());
        db.setCreatedDate(assetReturn.getCreatedDate());

        db.setLoginId(loginId);

        return assetReturnRepository.saveAndFlush(db);
    }

    
    /*
     * DELETE MULTIPLE AssetReturns AT ONE TIME BY Return Entry ID LIST
     */
    @Override
    public boolean multipleDelete(List<String> returnEntryIds) {
        assetReturnRepository.deleteAllById(returnEntryIds);
        return true;
    }
}