/*
**************************************************************************************
* Program Name  : AssetAllocationRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Allocation module such as:
*                 - Fetch single allocation by Allocation ID & Login ID
*                 - Auto-ID generation support
*                 - Fetch all allocations login-wise
*                 - Duplicate allocation validation
*
* Fields        : allocationId (PK),
*                 allocationCode,
*                 allocationDate,
*                 allocationType,
*                 requestedBy,
*                 approvedBy,
*                 status,
*                 assetId,
*                 assetName,
*                 assetType,
*                 assetMake,
*                 model,
*                 serialNumber,
*                 amcStatus,
*                 allocateTo,
*                 employeeName,
*                 department,
*                 location,
*                 allocationStartDate,
*                 expectedReturnDate,
*                 assetCondition,
*                 acknowledgedBy,
*                 acknowledgementDate,
*                 remarks,
*                 loginId
*
* Functions     : findByAllocationIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetAllocationServiceImpl
* Beans Accessed: AssetAllocation (Entity), asset_allocation (Table)
**************************************************************************************
*/
package com.coder.asset.allocation.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.asset.allocation.model.AssetAllocation;
@Repository
public interface AssetAllocationRepository extends JpaRepository<AssetAllocation, String> {

    /* FETCH SINGLE */
    Optional<AssetAllocation> findByAssetallocationIdAndLoginId(
            String assetallocationId,
            String loginId
    );

    /* AUTO ID */
    @Query("""
        SELECT a.assetallocationId
        FROM AssetAllocation a
        WHERE a.assetallocationId LIKE CONCAT(:prefix, '%')
        ORDER BY a.assetallocationId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /* FETCH ALL */
    List<AssetAllocation> findAllByLoginId(String loginId);

    /* DUPLICATE CHECK */
    @Query("""
        SELECT a FROM AssetAllocation a
        WHERE a.assetallocationAssetId = :assetallocationAssetId
        AND a.assetallocationAllocateTo = :assetallocationAllocateTo
        AND a.assetallocationDate = :assetallocationDate
        AND a.loginId = :loginId
    """)
    Optional<AssetAllocation> checkdublicateRecords(
            String assetallocationAssetId,
            String assetallocationAllocateTo,
            LocalDate assetallocationDate,
            String loginId
    );
    /* FETCH MY ASSET (EMPLOYEE BASED) */
    List<AssetAllocation> findAllByAssetallocationAllocateTo(String allocateTo);
}