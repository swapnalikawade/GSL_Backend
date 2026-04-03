/*
**************************************************************************************
* Program Name  : AssetReplacementServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Service implementation for Asset Replacement module.
*                 Handles business logic for Asset Replacement such as:
*                 - Auto generation of Replacement ID (REPL/YYYY/XXX)
*                 - Duplicate validation (CallId + ReplacementDate + LoginId)
*                 - Fetch, Save, Update and Delete operations
**************************************************************************************
*/
package com.coder.asset_replacement.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.asset_replacement.model.AssetReplacement;
import com.coder.asset_replacement.model.SaveToAssetReplacementResponse;
import com.coder.asset_replacement.repository.AssetReplacementRepository;
import com.coder.asset_replacement.service.AssetReplacementService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetReplacementServiceImpl implements AssetReplacementService {
	@Autowired
	private final AssetReplacementRepository assetReplacementRepository;

    /*
     * FETCH SINGLE AssetReplacement BY Replacement ID AND Login ID
     */
    @Override
    public AssetReplacement getSingleAssetReplacement(String assetReplacementId, String loginId) {

        Optional<AssetReplacement> assetReplacementOp =
                assetReplacementRepository.findByAssetReplacementIdAndLoginId(assetReplacementId, loginId);

        if (assetReplacementOp.isEmpty()) {
            throw new NoSuchElementException("Asset Replacement record does not exist!");
        }
        return assetReplacementOp.get();
    }

    /*
     * FETCH ALL AssetReplacement BY Login ID
     */
    @Override
    public List<AssetReplacement> getAllAssetReplacementByLoginId(String loginId) {
        return assetReplacementRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE AssetReplacement AT ONE TIME AND AUTO-GENERATE Replacement ID
     * Example: REPL/2026/001
     */
    @Override
    public SaveToAssetReplacementResponse saveAllAssetReplacement(List<AssetReplacement> assetReplacements) {

        String prefix = "REPL";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetReplacement> savedAssetReplacements = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetReplacementRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // REPL/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetReplacement a : assetReplacements) {

            Optional<AssetReplacement> exists =
                    assetReplacementRepository.checkDuplicateRecords(
                            a.getAssetReplacementCallId(),
                            a.getAssetReplacementDate(),
                            a.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Replacement already exists for Call ID: " + a.getAssetReplacementCallId()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            a.setAssetReplacementId(idPrefix + formattedNumber);

            if (a.getAssetReplacementDate() == null) {
                a.setAssetReplacementDate(LocalDate.now());
            }

            savedAssetReplacements.add(a);
        }

        List<AssetReplacement> saved = assetReplacementRepository.saveAll(savedAssetReplacements);

        SaveToAssetReplacementResponse response = new SaveToAssetReplacementResponse();
        response.setSavedAssetReplacement(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE AssetReplacement BY Replacement ID AND Login ID
     */
    @Override
    public AssetReplacement update(String assetReplacementId, AssetReplacement assetReplacement, String loginId) {

        Optional<AssetReplacement> assetReplacementOp =
                assetReplacementRepository.findByAssetReplacementIdAndLoginId(assetReplacementId, loginId);

        if (assetReplacementOp.isEmpty()) {
            throw new NoSuchElementException("Asset Replacement record does not exist!");
        }

        AssetReplacement db = assetReplacementOp.get();

        db.setAssetReplacementCode(assetReplacement.getAssetReplacementCode());
        db.setAssetReplacementDate(assetReplacement.getAssetReplacementDate());
        db.setAssetReplacementType(assetReplacement.getAssetReplacementType());
        db.setAssetReplacementCallId(assetReplacement.getAssetReplacementCallId());
        db.setAssetReplacementInitiatedBy(assetReplacement.getAssetReplacementInitiatedBy());
        db.setDepartment(assetReplacement.getDepartment());

        db.setOldAssetId(assetReplacement.getOldAssetId());
        db.setOldAssetName(assetReplacement.getOldAssetName());
        db.setOldAssetType(assetReplacement.getOldAssetType());
        db.setOldAssetSerialNumber(assetReplacement.getOldAssetSerialNumber());
        db.setOldAmcStatus(assetReplacement.getOldAmcStatus());
        db.setAssetCondition(assetReplacement.getAssetCondition());
        db.setAssetFaultDescription(assetReplacement.getAssetFaultDescription());
        db.setNewAssetId(assetReplacement.getNewAssetId());
        db.setNewAssetName(assetReplacement.getNewAssetName());
        db.setNewAssetSerialNumber(assetReplacement.getNewAssetSerialNumber());
        db.setStatus(assetReplacement.getStatus());

        db.setLoginId(loginId);

        return assetReplacementRepository.saveAndFlush(db);
    }

    /*
     * DELETE MULTIPLE AssetReplacement AT ONE TIME BY Replacement ID LIST
     */
    @Override
    public boolean multipleDelete(List<String> replacementIds) {
        assetReplacementRepository.deleteAllById(replacementIds);
        return true;
    }
    
    @Override
    public List<AssetReplacement> fetchAllAssetReplacement(){
    	return assetReplacementRepository.findAll();
    }
}
