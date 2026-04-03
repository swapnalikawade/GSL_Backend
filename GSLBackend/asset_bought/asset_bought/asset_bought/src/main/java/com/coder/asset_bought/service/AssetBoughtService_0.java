/*
**************************************************************************************
* Program Name  : AssetBoughtService.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Service interface for Asset Bought (Misc Purchase) module.
*
* Description   : Defines business operations for:
*                 - Fetch single Asset Bought record login-wise
*                 - Fetch all Asset Bought records login-wise
*                 - Save multiple Asset Bought records with auto-ID generation
*                 - Update Asset Bought record
*                 - Delete single / multiple Asset Bought records
**************************************************************************************
*/
package com.coder.asset_bought.service;

import java.util.List;

import com.coder.asset_bought.model.AssetBought;
import com.coder.asset_bought.model.SaveToAssetBoughtResponse;

public interface AssetBoughtService {

    /*
     * FETCH SINGLE AssetBought BY MiscPurchase ID AND Login ID
     */
    AssetBought getSingleAssetBought(String assetBoughtMiscPurchaseId, String loginId);

    /*
     * FETCH ALL AssetBought RECORDS BY Login ID
     */
    List<AssetBought> getAllAssetBoughtByLoginId(String loginId);
    
    /*
     * FETCH ALL ASSET BOUGHT
     */
    List<AssetBought> fetchAllAssetBought();
    
    /*
     * SAVE MULTIPLE AssetBought RECORDS AT ONE TIME 
     * AND CREATE EACH MiscPurchase ID AUTOMATICALLY
     * Example: MISC/2026/001
     */
    SaveToAssetBoughtResponse saveAllAssetBought(List<AssetBought> assetBoughtList);

    /*
     * UPDATE SINGLE AssetBought BY MiscPurchase ID AND Login ID
     */
    AssetBought update(String assetBoughtMiscPurchaseId, AssetBought assetBought, String loginId);

    /*
     * DELETE MULTIPLE AssetBought RECORDS AT ONE TIME BY MiscPurchase ID LIST
     */
    boolean multipleDelete(List<String> miscPurchaseIds);
}
