/*
**************************************************************************************
* Program Name  : AssetMakeRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Make master module
*                 such as Fetch, Auto-Id generation support and Duplicate validation.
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
* Functions     : findByAssetMakeIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetMakeServiceImpl
* Beans Accessed: AssetMake (Entity), assetmake_info (Table)
**************************************************************************************
*/
package com.coder.assetmake.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.coder.assetmake.model.AssetMake;

@Repository
public interface AssetMakeRepository extends JpaRepository<AssetMake, String> {

    /*
     * FIND LAST AssetMake ID FOR AUTO GENERATION
     * Example: MAKE/2026/001
     */
    @Query("SELECT d.assetMakeId FROM AssetMake d " +
           "WHERE d.assetMakeId LIKE CONCAT(:prefix, '%') " +
           "ORDER BY d.assetMakeId DESC")
    List<String> findTopByPrefix(
            @org.springframework.data.repository.query.Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL AssetMake BY Login ID
     */
    List<AssetMake> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE AssetMake NAME LOGIN-WISE
     */
    @Query("""
    		SELECT a FROM AssetMake a 
    		WHERE a.assetMakeName = :assetMakeName 
    		AND a.assetMakeCreatedDate = :assetMakeCreatedDate 
    		AND a.loginId = :loginId
    		""")
    		Optional<AssetMake> checkDuplicateRecords(
    		        String assetMakeName,
    		        LocalDate assetMakeCreatedDate,
    		        String loginId);
}
