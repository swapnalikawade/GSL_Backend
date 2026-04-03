/*
**************************************************************************************
* Program Name  : AssetBoughtRepository.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To perform database operations for Asset Bought (Misc Purchase) module.
*
* Description   : This repository provides methods for:
*                 - Fetch single AssetBought record login-wise
*                 - Auto-generate Misc Purchase ID
*                 - Fetch all records login-wise
*                 - Duplicate validation (Invoice + Purchase Date)
*                 - Safe delete login-wise
*
* Fields        : miscPurchaseId (PK),
*                 billInvoiceNo,
*                 purchaseDate,
*                 loginId
*
* Functions     : findByMiscPurchaseIdAndLoginId(),
*                 findTopByPrefix(),
*                 findAllByLoginId(),
*                 checkDuplicateRecords(),
*                 deleteByMiscPurchaseIdAndLoginId(),
*                 existsByBillInvoiceNoAndLoginId()
*
* Called From   : AssetBoughtServiceImpl
* Beans Accessed: AssetBought (Entity), asset_bought_info (Table)
**************************************************************************************
*/
package com.coder.asset_bought.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.coder.asset_bought.model.AssetBought;

@Repository
public interface AssetBoughtRepository extends JpaRepository<AssetBought, String> {

    /*
     * FETCH SINGLE AssetBought BY MiscPurchaseId AND Login ID
     */
    Optional<AssetBought> findByAssetBoughtMiscPurchaseIdAndLoginId(String assetBoughtMiscPurchaseId, String loginId);

    /*
     * FIND LAST MiscPurchase ID FOR AUTO GENERATION
     * Example: MISC/2026/001
     */
    @Query("""
        SELECT a.assetBoughtMiscPurchaseId 
        FROM AssetBought a
        WHERE a.assetBoughtMiscPurchaseId LIKE CONCAT(:prefix, '%')
        ORDER BY a.assetBoughtMiscPurchaseId DESC
    """)
    List<String> findTopByPrefix(
            @Param("prefix") String prefix,
            Pageable pageable
    );

    /*
     * FETCH ALL AssetBought RECORDS BY Login ID
     */
    List<AssetBought> findAllByLoginId(String loginId);

    /*
     * CHECK DUPLICATE AssetBought (Invoice + PurchaseDate + LoginId)
     */
    @Query("""
        SELECT a FROM AssetBought a 
        WHERE a.assetBoughtBillInvoiceNo = :assetBoughtBillInvoiceNo
          AND a.assetBoughtPurchaseDate = :assetBoughtPurchaseDate
          AND a.loginId = :loginId
    """)
    Optional<AssetBought> checkDuplicateRecords(
            @Param("assetBoughtBillInvoiceNo") String assetBoughtBillInvoiceNo,
            @Param("assetBoughtPurchaseDate") LocalDate assetBoughtPurchaseDate,
            @Param("loginId") String loginId
    );

    /*
     * DELETE BY ID + LOGIN ID (SAFETY)
     */
    void deleteByAssetBoughtMiscPurchaseIdAndLoginId(String assetBoughtMiscPurchaseId, String loginId);

    /*
     * QUICK DUPLICATE CHECK (Boolean)
     */
    boolean existsByAssetBoughtBillInvoiceNoAndLoginId(String assetBoughtBillInvoiceNo, String loginId);
}
