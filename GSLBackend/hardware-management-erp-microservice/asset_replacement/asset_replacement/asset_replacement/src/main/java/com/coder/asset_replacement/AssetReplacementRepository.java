/*
**************************************************************************************
* Program Name  : AssetReplacementRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Replacement module such as
*                 Fetching records, Auto-ID support, Duplicate validation and Safe delete.
*
* 
* Functions     : findByReplacementIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords(),
*                 deleteByReplacementIdAndLoginId()
*
* Called From   : AssetReplacementServiceImpl
* Beans Accessed: AssetReplacement (Entity), asset_replacement_info (Table)
**************************************************************************************
*/
package com.coder.asset_replacement.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.asset_replacement.model.AssetReplacement;

@Repository
public interface AssetReplacementRepository extends JpaRepository<AssetReplacement, String> {

    /*
     * FETCH SINGLE AssetReplacement BY Replacement ID AND Login ID
     */
    Optional<AssetReplacement> findByAssetReplacementIdAndLoginId(String assetReplacementId, String loginId);

    /*
     * FIND LAST Replacement ID FOR AUTO GENERATION
     * Example: REPL/2026/001
     */
    @Query("""
        SELECT a.assetReplacementId 
        FROM AssetReplacement a
        WHERE a.assetReplacementId LIKE CONCAT(:prefix, '%')
        ORDER BY a.assetReplacementId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL AssetReplacement RECORDS BY Login ID
     */
    List<AssetReplacement> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE AssetReplacement (CallId + ReplacementDate + LoginId)
     */
    @Query("""
        SELECT a FROM AssetReplacement a 
        WHERE a.assetReplacementCallId = :assetReplacementCallId
          AND a.assetReplacementDate = :assetReplacementDate
          AND a.loginId = :loginId
    """)
    Optional<AssetReplacement> checkDuplicateRecords( String assetReplacementCallId, LocalDate assetReplacementDate,  String loginId   );

    /*
     * SAFE DELETE BY ReplacementId + LoginId
     */
    void deleteByAssetReplacementIdAndLoginId(String assetReplacementId, String loginId);

    /*
     * QUICK DUPLICATE CHECK (Boolean)
     */
    boolean existsByAssetReplacementCallIdAndLoginId(String assetReplacementCallId, String loginId);
}
