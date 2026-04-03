/*
**************************************************************************************
* Program Name  : AssetStatusChangeServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Business logic implementation for Asset Status Change module.
*
* Description   : This service class contains core business logic for Asset Status Change
*                 operations such as:
*                 - Fetch single record by assetStatusChangeId and LoginId
*                 - Fetch all records login-wise
*                 - Save multiple records with auto-generated Status Change Code (ASC/YYYY/NNN)
*                 - Duplicate validation (AssetId + ChangeDate + NewStatus + LoginId)
*                 - Update existing records
*                 - Delete single and multiple records
*
* Methods       :
*   - getSingleAssetStatusChange()
*   - getAllAssetStatusChangeByLoginId()
*   - saveAllAssetStatusChange()
*   - update()
*   - delete()
*   - multipleDelete()
*
* Called From   : AssetStatusChangeController
* Calls To      : AssetStatusChangeRepository
* Beans Used    : AssetStatusChangeRepository
**************************************************************************************
*/
package com.coder.asset_status_change.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.asset_status_change.model.AssetStatusChange;
import com.coder.asset_status_change.model.SaveToAssetStatusChangeResponse;
import com.coder.asset_status_change.repository.AssetStatusChangeRepository;
import com.coder.asset_status_change.service.AssetStatusChangeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetStatusChangeServiceImpl implements AssetStatusChangeService {

    @Autowired
    private final AssetStatusChangeRepository assetStatusChangeRepository;

    /*
     * FETCH SINGLE Asset Status Change BY assetStatusChangeId AND LoginId
     */
    @Override
    public AssetStatusChange getSingleAssetStatusChange(String assetStatusChangeId, String loginId) {
        Optional<AssetStatusChange> assetStatusChangeOp =
                assetStatusChangeRepository.findByAssetStatusChangeIdAndLoginId(assetStatusChangeId, loginId);

        if (assetStatusChangeOp.isEmpty()) {
            throw new NoSuchElementException("Asset Status Change record does not exist!");
        }
        return assetStatusChangeOp.get();
    }

    /*
     * FETCH ALL Asset Status Change BY LoginId
     */
    @Override
    public List<AssetStatusChange> getAllAssetStatusChangeByLoginId(String loginId) {
        return assetStatusChangeRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE Asset Status Change AND AUTO GENERATE CODE
     * Example: ASC/2026/001
     */
    @Override
    public SaveToAssetStatusChangeResponse saveAllAssetStatusChange(List<AssetStatusChange> assetStatusChanges) {

        String prefix = "ASC";
        int currentYear = Year.now().getValue();
        String codePrefix = prefix + "/" + currentYear + "/";

        List<AssetStatusChange> toSave = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingCodes =
                assetStatusChangeRepository.findTopByPrefix(codePrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingCodes.isEmpty()) {
            String latestCode = existingCodes.get(0);   // ASC/2026/001
            String[] parts = latestCode.split("/");
            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetStatusChange a : assetStatusChanges) {

            Optional<AssetStatusChange> exists =
                    assetStatusChangeRepository.checkDuplicateRecords(
                            a.getAssetId(),
                            a.getAssetStatusChangeDate(),
                            a.getAssetNewStatus(),
                            a.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Status change already exists for Asset ID " + a.getAssetId()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            String generatedId = codePrefix + formattedNumber;

            a.setAssetStatusChangeId(generatedId);     // ✅ MUST (ID auto-generate manually)
            a.setAssetStatusChangeCode(generatedId);   // ✅ optional (if same as ID)

            toSave.add(a);
        }

        List<AssetStatusChange> saved = assetStatusChangeRepository.saveAll(toSave);

        SaveToAssetStatusChangeResponse response = new SaveToAssetStatusChangeResponse();
        response.setSavedAssetStatusChange(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE Asset Status Change BY assetStatusChangeId AND LoginId
     */
    @Override
    public AssetStatusChange updateAssetStatusChange(
            String assetStatusChangeId,
            String loginId,
            AssetStatusChange req) {

        AssetStatusChange db = assetStatusChangeRepository
                .findByAssetStatusChangeIdAndLoginId(assetStatusChangeId, loginId)
                .orElseThrow(() ->
                        new NoSuchElementException("Record not found!"));

        /* 🔥 UPDATE FIELDS */
        db.setAssetStatusChangeCode(req.getAssetStatusChangeCode());
        db.setAssetStatusCreatedDate(req.getAssetStatusCreatedDate());
        db.setAssetStatusChangeDate(req.getAssetStatusChangeDate());

        db.setAssetId(req.getAssetId());
        db.setAssetName(req.getAssetName());
        db.setAssetType(req.getAssetType());
        db.setAssetSerialNumber(req.getAssetSerialNumber());

        db.setAssetCurrentStatus(req.getAssetCurrentStatus());
        db.setAssetNewStatus(req.getAssetNewStatus());

        db.setAssetStatusChangeReason(req.getAssetStatusChangeReason());
        db.setAssetStatusChangeRemarks(req.getAssetStatusChangeRemarks());

        db.setAssetChangeInitiatedBy(req.getAssetChangeInitiatedBy());
        db.setAssetChangeApprovedBy(req.getAssetChangeApprovedBy());
        db.setAssetStatusChangeAssignedTo(req.getAssetStatusChangeAssignedTo());

        db.setAssetRepairVendor(req.getAssetRepairVendor());
        db.setAssetExpectedReturnDate(req.getAssetExpectedReturnDate());
        db.setRepairCost(req.getRepairCost());

        db.setReplacementAssetId(req.getReplacementAssetId());
        db.setReplacementDate(req.getReplacementDate());

        db.setScrapReason(req.getScrapReason());
        db.setScrapDate(req.getScrapDate());

        db.setCallId(req.getCallId());
        db.setAllocationId(req.getAllocationId());
        db.setReturnId(req.getReturnId());
        db.setReplacementId(req.getReplacementId());

        db.setApprovalStatus(req.getApprovalStatus());
        db.setApprovalDate(req.getApprovalDate());

        db.setAssetStatus(req.getAssetStatus());
        db.setLoginId(loginId);

        return assetStatusChangeRepository.save(db);
    }
    /*
     * DELETE MULTIPLE Asset Status Change BY assetStatusChangeId LIST
     */
    @Override
    public boolean deleteMultipleAssetStatusChange(List<String> ids) {
        assetStatusChangeRepository.deleteAllById(ids);
        return true;
    }
    
    @Override
    public List<AssetStatusChange> fetchAllAssetStatusChange(){
    	return assetStatusChangeRepository.findAll();
    }

}
