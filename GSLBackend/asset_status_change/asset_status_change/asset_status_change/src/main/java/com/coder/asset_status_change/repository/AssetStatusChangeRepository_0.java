/*
**************************************************************************************
* Program Name  : AssetStatusChangeRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Status Change module
*                 such as Fetch, Auto-ID support, and Duplicate validation.
*
* Fields        : statusChangeId (PK),
*                 statusChangeCode,
*                 changeDate,
*                 assetId,
*                 assetName,
*                 currentStatus,
*                 newStatus,
*                 changeReason,
*                 initiatedBy,
*                 approvedBy,
*                 assetType,
*                 assetMake,
*                 assetModel,
*                 serialNumber,
*                 location,
*                 assignedTo,
*                 repairVendor,
*                 expectedReturnDate,
*                 replacementReference,
*                 scrapReference,
*                 disposalDate,
*                 remarks,
*                 createdDate,
*                 status,
*                 loginId
*
* Functions     : findByStatusChangeIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetStatusChangeServiceImpl
* Beans Accessed: AssetStatusChange (Entity), asset_status_change (Table)
**************************************************************************************
*/
package com.coder.asset_status_change.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.asset_status_change.model.AssetStatusChange;

@Repository
public interface AssetStatusChangeRepository extends JpaRepository<AssetStatusChange, String> {

    /*
     * FETCH SINGLE Asset Status Change BY StatusChangeId AND LoginId
     */
    Optional<AssetStatusChange> findByAssetStatusChangeIdAndLoginId(String assetStatusChangeId, String loginId);

    /*
     * FIND LAST Status Change CODE FOR AUTO GENERATION
     * Example: ASC/2026/001
     */
    @Query("""
            SELECT a.assetStatusChangeCode
            FROM AssetStatusChange a
            WHERE a.assetStatusChangeCode LIKE CONCAT(:prefix, '%')
            ORDER BY a.assetStatusChangeCode DESC
        """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL Asset Status Change RECORDS BY Login ID
     */
    List<AssetStatusChange> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE Asset Status Change
     * (AssetId + ChangeDate + LoginId)
     */
    @Query("""
    	    SELECT a FROM AssetStatusChange a 
    	    WHERE a.assetId = :assetId
    	      AND a.assetStatusChangeDate = :assetStatusChangeDate
    	      AND a.assetNewStatus = :assetNewStatus
    	      AND a.loginId = :loginId
    	""")
    	Optional<AssetStatusChange> checkDuplicateRecords(
    	        @Param("assetId") String assetId,
    	        @Param("assetStatusChangeDate") LocalDate assetStatusChangeDate,
    	        @Param("assetNewStatus") String assetNewStatus,
    	        @Param("loginId") String loginId
    	);
}
