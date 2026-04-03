/*
**************************************************************************************
* Program Name  : AssetBoughtServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Service implementation for Asset Bought (Misc Purchase) module.
*
* Description   : Handles business logic for:
*                 - Fetch single Asset Bought record login-wise
*                 - Fetch all Asset Bought records login-wise
*                 - Save multiple Asset Bought records with auto-ID generation
*                 - Update Asset Bought record
*                 - Delete single / multiple Asset Bought records
*
* Called From   : AssetBoughtController
* Beans Accessed: AssetBoughtRepository
**************************************************************************************
*/
package com.coder.asset_bought.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.asset_bought.model.AssetBought;
import com.coder.asset_bought.model.SaveToAssetBoughtResponse;
import com.coder.asset_bought.repository.AssetBoughtRepository;
import com.coder.asset_bought.service.AssetBoughtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetBoughtServiceImpl implements AssetBoughtService {

    @Autowired
    private final AssetBoughtRepository assetBoughtRepository;

    /*
     * FETCH SINGLE AssetBought BY MiscPurchase ID AND Login ID
     */
    @Override
    public AssetBought getSingleAssetBought(String assetBoughtMiscPurchaseId, String loginId) {

        Optional<AssetBought> assetBoughtOp =
                assetBoughtRepository.findByAssetBoughtMiscPurchaseIdAndLoginId(assetBoughtMiscPurchaseId, loginId);

        if (assetBoughtOp.isEmpty()) {
            throw new NoSuchElementException("Asset Bought record does not exist!");
        }
        return assetBoughtOp.get();
    }

    /*
     * FETCH ALL AssetBought BY Login ID
     */
    @Override
    public List<AssetBought> getAllAssetBoughtByLoginId(String loginId) {

        List<AssetBought> list = assetBoughtRepository.findAllByLoginId(loginId);

//        if (list == null || list.isEmpty()) {
//            throw new NoSuchElementException("No Asset Bought Found");
//        }

        return list;
    }
    /*
     * SAVE MULTIPLE AssetBought AT ONE TIME AND AUTO-GENERATE MiscPurchase ID
     * Example: MISC/2026/001
     */
    @Override
    public SaveToAssetBoughtResponse saveAllAssetBought(List<AssetBought> assetBoughtList) {

        String prefix = "MISC";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetBought> savedAssetBought = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetBoughtRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // MISC/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetBought a : assetBoughtList) {

            Optional<AssetBought> exists =
                    assetBoughtRepository.checkDuplicateRecords(
                            a.getAssetBoughtBillInvoiceNo(),
                            a.getAssetBoughtPurchaseDate(),
                            a.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Asset already exists with Invoice No: " + a.getAssetBoughtBillInvoiceNo()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            a.setAssetBoughtMiscPurchaseId(idPrefix + formattedNumber);

            if (a.getAssetBoughtCreatedDate() == null) {
                a.setAssetBoughtCreatedDate(LocalDate.now());
            }

            savedAssetBought.add(a);
        }

        List<AssetBought> saved = assetBoughtRepository.saveAll(savedAssetBought);

        SaveToAssetBoughtResponse response = new SaveToAssetBoughtResponse();
        response.setSavedAssetBought(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE AssetBought BY MiscPurchase ID AND Login ID
     */
    @Override
    public AssetBought update(String assetBoughtMiscPurchaseId, AssetBought assetBought, String loginId) {

        Optional<AssetBought> assetBoughtOp =
                assetBoughtRepository.findByAssetBoughtMiscPurchaseIdAndLoginId(assetBoughtMiscPurchaseId, loginId);

        if (assetBoughtOp.isEmpty()) {
            throw new NoSuchElementException("Asset Bought record does not exist!");
        }

        AssetBought db = assetBoughtOp.get();

        // ---- Update fields ----
        db.setAssetBoughtMiscPurchaseCode(assetBought.getAssetBoughtMiscPurchaseCode());
        db.setAssetBoughtAssetCategory(assetBought.getAssetBoughtAssetCategory());
        db.setAssetBoughtAssetType(assetBought.getAssetBoughtAssetType());
        db.setAssetBoughtItemName(assetBought.getAssetBoughtItemName());
        db.setAssetBoughtDepartment(assetBought.getAssetBoughtDepartment());
        db.setAssetBoughtVendor(assetBought.getAssetBoughtVendor());
        db.setAssetBoughtSerialNumber(assetBought.getAssetBoughtSerialNumber());
        db.setAssetBoughtAssetStatus(assetBought.getAssetBoughtAssetStatus());
        db.setAssetBoughtPurchaseDate(assetBought.getAssetBoughtPurchaseDate());
        db.setAssetBoughtBillInvoiceNo(assetBought.getAssetBoughtBillInvoiceNo());
        db.setAssetBoughtAttachment(assetBought.getAssetBoughtAttachment());
        db.setAssetBoughtPurchasedBy(assetBought.getAssetBoughtPurchasedBy());
        db.setAssetBoughtStatus(assetBought.getAssetBoughtStatus());
        db.setAssetBoughtRemarks(assetBought.getAssetBoughtRemarks());
        db.setAssetBoughtUpdatedDate(LocalDate.now());
        db.setLoginId(loginId);

        return assetBoughtRepository.saveAndFlush(db);
    }

    /*
     * DELETE MULTIPLE AssetBought AT ONE TIME BY MiscPurchase ID LIST
     */
    @Override
    public boolean multipleDelete(List<String> miscPurchaseIds) {
        assetBoughtRepository.deleteAllById(miscPurchaseIds);
        return true;
    }
    
    @Override
    public List<AssetBought> fetchAllAssetBought(){
    	return assetBoughtRepository.findAll();
    }
}
