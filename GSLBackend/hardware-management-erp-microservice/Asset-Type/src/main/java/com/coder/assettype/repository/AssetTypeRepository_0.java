/*
**************************************************************************************
* Program Name  : AssetTypeRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Type master module
*                 such as Fetch, Auto-Id generation, and Duplicate validation.
*
* Fields        : assetTypeId (PK),
*                 assetTypeCode,
*                 assetTypeName,
*                 assetCategory,
*                 assetTypeDescription,
*                 amcApplicable,
*                 requiresSerialNo,
*                 defaultSla,
*                 assetTypeCreatedDate,
*                 status,
*                 loginId
*
* Functions     : findByAssetTypeIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetTypeServiceImpl
* Beans Accessed: AssetType (Entity), assetType_info (Table)
**************************************************************************************
*/
package com.coder.assettype.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import com.coder.assettype.model.AssetType;   // 🔥 MISSING IMPORT

@Repository
public interface AssetTypeRepository extends JpaRepository<AssetType, String> {

    /*
     * FETCH SINGLE AssetType BY AssetType ID AND Login ID
     */
    Optional<AssetType> findByAssetTypeIdAndLoginId(String assetTypeId, String loginId);

    /*
     * FIND LAST AssetType ID FOR AUTO GENERATION
     * Example: ATY/2026/001
     */
    @Query("SELECT d.assetTypeId FROM AssetType d " +
           "WHERE d.assetTypeId LIKE CONCAT(:prefix, '%') " +
           "ORDER BY d.assetTypeId DESC")
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL AssetType BY Login ID
     */
    List<AssetType> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE AssetType NAME LOGIN-WISE
     */
    @Query("SELECT a FROM AssetType a WHERE a.assetTypeName = :assetTypeName AND a.assetTypeCreatedDate = :assetTypeCreatedDate AND a.loginId = :loginId")

    Optional<AssetType> checkDuplicateRecords(String assetTypeName, LocalDate assetTypeCreatedDate, String loginId);
}
