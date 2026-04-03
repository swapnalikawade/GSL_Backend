/*
**************************************************************************************
* Program Name  : AssetMakeServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To implement business logic for Asset Make master module.
*                 This service handles CRUD operations, auto ID generation,
*                 duplicate validation and login-wise data management for Asset Make.
*
* Fields        : assetMakeId (PK),
*                 assetMakeCode,
*                 assetMakeName,
*                 assetCategory,
*                 supportedAssetTypes,
*                 countryOfOrigin,
*                 website,
*                 supportEmail,
*                 supportContactNo,
*                 description,
*                 assetMakeStatus,
*                 assetMakeCreatedDate,
*                 loginId
*
* Functions     : getSingleAssetMake(),
*                 getAllAssetMakeByLoginId(),
*                 saveAllAssetMake(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* Called From   : AssetMakeController
* Uses          : AssetMakeRepository
* Implements    : AssetMakeService
* Beans Accessed: AssetMake (Entity), assetmake_info (Table)
**************************************************************************************
*/
package com.coder.assetmake.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.assetmake.model.AssetMake;
import com.coder.assetmake.model.SaveAssetMakeResponse;
import com.coder.assetmake.repository.AssetMakeRepository;
import com.coder.assetmake.service.AssetMakeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetMakeServiceImpl implements AssetMakeService {

    @Autowired
    private final AssetMakeRepository assetMakeRepository;

    /* FETCH SINGLE AssetMake BY AssetMake ID */
    @Override
    public AssetMake getSingleAssetMake(String assetMakeId) {
        Optional<AssetMake> assetMakeOp =
                assetMakeRepository.findById(assetMakeId);

        if (assetMakeOp.isEmpty()) {
            throw new NoSuchElementException("Asset Make record does not exist!");
        }
        return assetMakeOp.get();
    }
    
    /* FETCH ALL ASSET MAKE */
    @Override
    public List<AssetMake> fetchAllAssetMake(){
    	return assetMakeRepository.findAll();
    }
    

    /* FETCH ALL AssetMake BY Login ID */
    @Override
    public List<AssetMake> getAllAssetMakeByLoginId(String loginId) {
        return assetMakeRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE AssetMake AT ONE TIME AND AUTO-GENERATE ID
     * Example: AMK/2026/001
     */
    @Override
    public SaveAssetMakeResponse saveAllAssetMake(List<AssetMake> assetMakes) {

        String prefix = "AMK";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetMake> saveToAssetMake = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetMakeRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // AMK/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetMake d : assetMakes) {

            Optional<AssetMake> exists =
                    assetMakeRepository.checkDuplicateRecords(
                            d.getAssetMakeName(),d.getAssetMakeCreatedDate(), d.getLoginId());

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Asset Make already exists: " + d.getAssetMakeName());
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            d.setAssetMakeId(idPrefix + formattedNumber);
            saveToAssetMake.add(d);
        }

        List<AssetMake> saved = assetMakeRepository.saveAll(saveToAssetMake);

        SaveAssetMakeResponse response = new SaveAssetMakeResponse();
        response.setSaveAssetMake(saved);
        response.setDublicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE AssetMake BY AssetMake ID
     */
    @Override
    public AssetMake update(String assetMakeId, AssetMake assetMake) {

        Optional<AssetMake> assetMakeOP =
                assetMakeRepository.findById(assetMakeId);

        if (assetMakeOP.isEmpty()) {
            throw new NoSuchElementException("Asset Make record does not exist!");
        }

        AssetMake assetMakedb = assetMakeOP.get();

        assetMakedb.setAssetMakeassetMakeCode(assetMake.getAssetMakeassetMakeCode());
        assetMakedb.setAssetMakeName(assetMake.getAssetMakeName());
        assetMakedb.setAssetMakeassetType(assetMake.getAssetMakeassetType());

        assetMakedb.setAssetMakeCountryOfOrigin(assetMake.getAssetMakeCountryOfOrigin());
        assetMakedb.setAssetMakeVendorName(assetMake.getAssetMakeVendorName());
        assetMakedb.setAssetMakeSupportEmail(assetMake.getAssetMakeSupportEmail());
        assetMakedb.setAssetMakePhoneNumber(assetMake.getAssetMakePhoneNumber());
        assetMakedb.setAssetMakeSupportWebsite(assetMake.getAssetMakeSupportWebsite());
        assetMakedb.setAssetMakeReplacementPolicy(assetMake.getAssetMakeReplacementPolicy());

        assetMakedb.setAssetMakeUpdatedDate(LocalDate.now());
        assetMakedb.setLoginId(assetMake.getLoginId());

        return assetMakeRepository.saveAndFlush(assetMakedb);
    }

    /*
     * DELETE MULTIPLE AssetMake AT ONE TIME BY AssetMake ID LIST
     */
    @Override
    public boolean multipalDelete(List<String> assetMakeIds) {
        assetMakeRepository.deleteAllById(assetMakeIds);
        return true;
    }
}
