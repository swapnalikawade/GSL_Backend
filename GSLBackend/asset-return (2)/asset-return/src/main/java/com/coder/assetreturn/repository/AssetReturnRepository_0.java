/*
**************************************************************************************
* Program Name  : AssetReturnRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Return module such as
*                 fetch single record, fetch all records login-wise, auto-id support
*                 and duplicate validation while saving Asset Return entries.
*
* Fields        : returnEntryId (PK),
*                 returnDate,
*                 returnType,
*                 returnStatus,
*                 allocationId,
*                 allocationDate,
*                 allocationLocation,
*                 assetId,
*                 assetName,
*                 assetType,
*                 assetMake,
*                 assetModel,
*                 serialNumber,
*                 returnedBy,
*                 department,
*                 assetConditionOnReturn,
*                 workingStatus,
*                 inspectionDate,
*                 amcStatus,
*                 storeLocation,
*                 recordStatus,
*                 loginId,
*                 createdDate
*
* Functions     : findByReturnEntryIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetReturnServiceImpl
* Beans Accessed: AssetReturn (Entity), asset_return-info (Table)
**************************************************************************************
*/

package com.coder.assetreturn.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.assetreturn.model.AssetReturn;
@Repository
public interface AssetReturnRepository extends JpaRepository<AssetReturn, String> {

    /*
     * FETCH SINGLE AssetReturn BY ID AND Login ID
     */
    Optional<AssetReturn> findByAssetreturnEntryIdAndLoginId(String assetreturnEntryId, String loginId);

    /*
     * FIND LAST Return Entry ID FOR AUTO GENERATION
     */
    @Query("""
        SELECT r.assetreturnEntryId
        FROM AssetReturn r
        WHERE r.assetreturnEntryId LIKE CONCAT(:prefix, '%')
        ORDER BY r.assetreturnEntryId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL AssetReturns BY Login ID
     */
    List<AssetReturn> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE (Allocation + Return Date)
     */
    @Query("""
        SELECT r FROM AssetReturn r 
        WHERE r.allocationId = :allocationId
          AND r.assetreturnDate = :returnDate
          AND r.loginId = :loginId
    """)
    Optional<AssetReturn> checkDuplicateRecords(
            @Param("allocationId") String allocationId,
            @Param("returnDate") LocalDate returnDate,
            @Param("loginId") String loginId
    );
}