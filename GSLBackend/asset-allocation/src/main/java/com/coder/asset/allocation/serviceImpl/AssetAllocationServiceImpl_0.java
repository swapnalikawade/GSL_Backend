/*
**************************************************************************************
* Program Name  : AssetAllocationServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To implement business logic for Asset Allocation module.
*                 This service handles:
*                 - Fetch single allocation record
*                 - Fetch all allocations login-wise
*                 - Save multiple allocations with auto-generated IDs
*                 - Duplicate validation
*                 - Update allocation
*                 - Delete single & multiple allocations
*
* Fields        : allocationId,
*                 assetId,
*                 allocateTo,
*                 allocationDate,
*                 loginId
*
* Functions     : getSingleAssetAllocation(),
*                 getAllAssetAllocationsByLoginId(),
*                 saveAllAssetAllocations(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* Called From   : AssetAllocationController
* Beans Accessed: AssetAllocationRepository, AssetAllocation (Entity)
**************************************************************************************
*/
package com.coder.asset.allocation.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.asset.allocation.model.AssetAllocation;
import com.coder.asset.allocation.model.SaveToAssetAllocationResponse;
import com.coder.asset.allocation.repository.AssetAllocationRepository;
import com.coder.asset.allocation.service.AssetAllocationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssetAllocationServiceImpl implements AssetAllocationService {

    @Autowired
    private final AssetAllocationRepository assetAllocationRepository;

    /*
     * FETCH SINGLE AssetAllocation BY Allocation ID AND Login ID
     */
    @Override
    public AssetAllocation getSingleAssetAllocation(String assetallocationId, String loginId) {
        Optional<AssetAllocation> assetAllocationOp =
                assetAllocationRepository.findByAssetallocationIdAndLoginId(assetallocationId, loginId);

        if (assetAllocationOp.isEmpty()) {
            throw new NoSuchElementException("Asset Allocation record does not exist!");
        }
        return assetAllocationOp.get();
    }
    /*
     * FETCH all Asset Allocation records from database
     */
    @Override
	public List<AssetAllocation> fetchAllAssetAllocation() {
		// TODO Auto-generated method stub
		return  assetAllocationRepository.findAll();
	}

    /*
     * FETCH ALL AssetAllocations BY Login ID
     */
    @Override
    public List<AssetAllocation> getAllAssetAllocationsByLoginId(String loginId) {
        return assetAllocationRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE AssetAllocations AT ONE TIME AND AUTO-GENERATE Allocation ID
     * Example: ALLOC/2026/001
     */
    @Override
    public SaveToAssetAllocationResponse saveAllAssetAllocations(List<AssetAllocation> assetAllocations) {

        String prefix = "ALLOC";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<AssetAllocation> savedAssetAllocations = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                assetAllocationRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // ALLOC/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (AssetAllocation a : assetAllocations) {

            Optional<AssetAllocation> exists =
                    assetAllocationRepository.checkdublicateRecords(
                            a.getAssetallocationId(),
                            a.getAssetallocationAllocateTo(),
                            a.getAssetallocationDate(),
                            a.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Allocation already exists for Asset " + a.getAssetallocationAssetName() +
                        " to Employee " + a.getAssetallocationAllocateTo()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            a.setAssetallocationId(idPrefix + formattedNumber);
            /* created date set */
            a.setCreatedDate(java.time.LocalDate.now());

            savedAssetAllocations.add(a);
        }

        List<AssetAllocation> saved = assetAllocationRepository.saveAll(savedAssetAllocations);

        SaveToAssetAllocationResponse response = new SaveToAssetAllocationResponse();
        response.setSavedAssetAllocations(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE AssetAllocation BY Allocation ID AND Login ID
     */
    @Override
    public AssetAllocation update(String assetallocationId,
                                  AssetAllocation assetAllocation,
                                  String loginId) {

        Optional<AssetAllocation> assetAllocationOP =
                assetAllocationRepository
                .findByAssetallocationIdAndLoginId(assetallocationId, loginId);

        if (assetAllocationOP.isEmpty()) {
            throw new NoSuchElementException("Asset Allocation record does not exist!");
        }

        AssetAllocation db = assetAllocationOP.get();

        /* ===== Allocation Basic Info ===== */

        db.setAssetallocationCode(assetAllocation.getAssetallocationCode());
        db.setAssetallocationDate(assetAllocation.getAssetallocationDate());
        db.setAssetallocationType(assetAllocation.getAssetallocationType());

        db.setAssetallocationRequestedBy(assetAllocation.getAssetallocationRequestedBy());
        db.setAssetallocationApprovedBy(assetAllocation.getAssetallocationApprovedBy());


        /* ===== Asset Info ===== */

        db.setAssetallocationAssetId(assetAllocation.getAssetallocationAssetId());
        db.setAssetallocationAssetName(assetAllocation.getAssetallocationAssetName());
        db.setAssetallocationAssetType(assetAllocation.getAssetallocationAssetType());

        db.setAssetallocationAssetMake(assetAllocation.getAssetallocationAssetMake());
        db.setAssetallocationModel(assetAllocation.getAssetallocationModel());
        db.setAssetallocationSerialNumber(assetAllocation.getAssetallocationSerialNumber());


        /* ===== Employee Info ===== */

        db.setAssetallocationAllocateTo(assetAllocation.getAssetallocationAllocateTo());
        db.setAssetallocationEmployeeName(assetAllocation.getAssetallocationEmployeeName());
        db.setAssetallocationDepartment(assetAllocation.getAssetallocationDepartment());
        db.setAssetallocationLocation(assetAllocation.getAssetallocationLocation());


        /* ===== Allocation Period ===== */

        db.setAssetallocationStartDate(assetAllocation.getAssetallocationStartDate());
        db.setAssetallocationExpectedReturnDate(
                assetAllocation.getAssetallocationExpectedReturnDate());


        /* ===== Asset Condition ===== */

        db.setAssetallocationCondition(assetAllocation.getAssetallocationCondition());
        db.setAssetallocationAcknowledgedBy(
                assetAllocation.getAssetallocationAcknowledgedBy());
        db.setAssetallocationAcknowledgementDate(
                assetAllocation.getAssetallocationAcknowledgementDate());


        /* ===== Extra ===== */

        db.setAssetallocationRemarks(assetAllocation.getAssetallocationRemarks());


        /* ===== Status ===== */

        db.setAssetallocationStatus(assetAllocation.getAssetallocationStatus());
        
        /*===== updated date set===== */

        db.setUpdatedDate(java.time.LocalDate.now());
        return assetAllocationRepository.saveAndFlush(db);
        }

    /*
     * DELETE MULTIPLE AssetAllocations AT ONE TIME BY Allocation ID LIST
     */
    @Override
    public boolean multipalDelete(List<String> allocationIds) {
        assetAllocationRepository.deleteAllById(allocationIds);
        return true;
    }
    @Override
    public List<AssetAllocation> getMyAssets(String loginId) {
        return assetAllocationRepository
                .findAllByAssetallocationAllocateTo(loginId);
    }
	
}
