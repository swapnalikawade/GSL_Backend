/*
**************************************************************************************
* Program Name  : AssetTypeServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To implement business logic for Asset Type master module.
*                 Handles Fetch, Save, Update, Delete and Auto-ID generation logic.
*
* Fields        : assetTypeRepository
*
* Functions     : getSingleAssetType(),
*                 getAllAssetTypeByLoginId(),
*                 saveAllAssetType(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* Called From   : AssetTypeController
* Implements    : AssetTypeService
* Beans Accessed: AssetTypeRepository
**************************************************************************************
*/
        package com.coder.assettype.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.coder.assettype.model.AssetType;
import com.coder.assettype.model.SaveAssetTypeResponse;
import com.coder.assettype.repository.AssetTypeRepository;
import com.coder.assettype.service.AssetTypeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AssetTypeServiceImpl implements AssetTypeService {

    private final AssetTypeRepository assetTypeRepository;

    @Override
    public AssetType getSingleAssetType(String assetTypeId) {
        return assetTypeRepository
                .findById(assetTypeId)
                .orElseThrow(() ->
                        new NoSuchElementException("Asset Type record does not exist!"));
    }
    
    @Override
    public List<AssetType> fetchAllAssetType(){
    	return assetTypeRepository.findAll();
    }

    @Override
    public List<AssetType> getAllAssetTypeByLoginId(String loginId) {
        return assetTypeRepository.findAllByLoginId(loginId);
    }

    @Override
    public SaveAssetTypeResponse saveAllAssetType(List<AssetType> assetTypes) {

        String prefix = "ATY";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetType> saveToAssetType = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetTypeRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;

        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetType d : assetTypes) {

            Optional<AssetType> exists =
                    assetTypeRepository.checkDuplicateRecords(
                            d.getAssetTypeName(),
                            d.getAssetTypeCreatedDate(),
                            d.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Asset Type already exists: " + d.getAssetTypeName());
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            d.setAssetTypeId(idPrefix + formattedNumber);
            d.setAssetTypeCreatedDate(LocalDate.now());
            saveToAssetType.add(d);
        }

        List<AssetType> saved = assetTypeRepository.saveAll(saveToAssetType);

        SaveAssetTypeResponse response = new SaveAssetTypeResponse();
        response.setSaveAssetType(saved);
        response.setDublicateMessages(duplicateMessages);

        return response;
    }

    @Override
    public AssetType update(String assetTypeId, AssetType assetType) {

        AssetType assetTypedb = assetTypeRepository
                .findById(assetTypeId)
                .orElseThrow(() ->
                        new NoSuchElementException("Asset Type record does not exist!"));

        assetTypedb.setAssetTypeCode(assetType.getAssetTypeCode());
        assetTypedb.setAssetTypeName(assetType.getAssetTypeName());
        assetTypedb.setAssetCategory(assetType.getAssetCategory());
        assetTypedb.setAssetTypeWarranty(assetType.getAssetTypeWarranty());
        assetTypedb.setAssetTypeWarrantyStartDate(assetType.getAssetTypeWarrantyStartDate());
        assetTypedb.setAssetTypeWarrantyEndDate(assetType.getAssetTypeWarrantyEndDate());
        assetTypedb.setAssetTypeWarrantyDuration(assetType.getAssetTypeWarrantyDuration());
        assetTypedb.setAssetTypeSerialNumber(assetType.getAssetTypeSerialNumber());
        assetTypedb.setAssetTypeUpdatedDate(LocalDate.now());
        assetTypedb.setAssetTypeCreatedBy(assetType.getAssetTypeCreatedBy());
        assetTypedb.setAssetstatus(assetType.getAssetstatus());
        assetTypedb.setLoginId(assetType.getLoginId());

        return assetTypeRepository.save(assetTypedb);
    }

    @Override
    public boolean multipleDelete(List<String> assetTypeIds) {
        assetTypeRepository.deleteAllById(assetTypeIds);
        return true;
    }
}