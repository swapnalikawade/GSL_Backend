/*
**************************************************************************************
* Program Name  : AssetRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Master module.
*
* Description   : This repository provides JPA methods to fetch single asset,
*                 fetch all assets login-wise, auto-generate Asset ID,
*                 and check duplicate asset records.
*
* Functions     : findByAssetIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords()
*
* Called From   : AssetServiceImpl
* Beans Accessed: Asset (Entity), asset_info (Table)
**************************************************************************************
*/
package com.coder.asset.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.asset.model.Asset;

@Repository
public interface AssetRepository extends JpaRepository<Asset, String> {

    /*
     * FETCH SINGLE Asset BY Asset ID AND Login ID
     */
    Optional<Asset> findByAssetIdAndLoginId(String assetId, String loginId);

    /*
     * FIND LAST Asset ID FOR AUTO GENERATION
     * Example: AST/2026/001
     */
    @Query("""
        SELECT a.assetId
        FROM Asset a
        WHERE a.assetId LIKE CONCAT(:prefix, '%')
        ORDER BY a.assetId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL Asset RECORDS BY Login ID
     */
    List<Asset> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE (Better Logic)
     * Based on Serial Number OR MAC OR IP
     */
    @Query("""
        SELECT a FROM Asset a
        WHERE (
              a.assetSerialNumber = :serialNumber
           OR a.assetMacNumber = :macNumber
           OR a.assetIpAddress = :ipAddress
        )
        AND a.loginId = :loginId
    """)
    Optional<Asset> checkDuplicateRecords(
            @Param("serialNumber") String serialNumber,
            @Param("macNumber") String macNumber,
            @Param("ipAddress") String ipAddress,
            @Param("loginId") String loginId
    );

    /*
     * DELETE BY ID + LOGIN ID (SAFE DELETE)
     */
    void deleteByAssetIdAndLoginId(String assetId, String loginId);

    /*
     * QUICK DUPLICATE CHECK (Boolean)
     */
    boolean existsByAssetSerialNumberAndLoginId(String assetSerialNumber, String loginId);

}