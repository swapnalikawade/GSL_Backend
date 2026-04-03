/*
**************************************************************************************
* Program Name  : AssetReplacementService.java
* Author        : Kawade Swapnali
* Date          : Fed 10, 2026
* System Name   : gasps
* SRF No.       :
* Purpose       : Service interface for Asset Replacement module.
*                 Defines business operations such as:
*                 - Fetch single Asset Replacement by ID & LoginId
*                 - Fetch all Asset Replacements by LoginId
*                 - Save multiple Asset Replacements with auto ID generation
*                 - Update Asset Replacement details
*                 - Delete single & multiple Asset Replacement records
**************************************************************************************
*/

package com.coder.asset_replacement.service;

import java.util.List;

import com.coder.asset_replacement.model.AssetReplacement;
import com.coder.asset_replacement.model.SaveToAssetReplacementResponse;

public interface AssetReplacementService {

    /*
     * FETCH SINGLE AssetReplacement BY Replacement ID AND Login ID
     */
    AssetReplacement getSingleAssetReplacement(String assetReplacementId, String loginId);

    /*
     * FETCH ALL AssetReplacement BY Login ID
     */
    List<AssetReplacement> getAllAssetReplacementByLoginId(String loginId);
    
    /*
     * FETCH ALL ASSET REPLACEMENT
     */
    List<AssetReplacement> fetchAllAssetReplacement();
    /*
     * SAVE MULTIPLE Ass[etReplacement RECORDS AT ONE TIME 
     * AND CREATE EACH Replacement ID AUTOMATICALLY
     * Example: REPL/2026/001
     */
    SaveToAssetReplacementResponse saveAllAssetReplacement(List<AssetReplacement> assetReplacementList);

    /*
     * UPDATE SINGLE AssetReplacement BY Replacement ID AND Login ID
     */
    AssetReplacement update(String assetReplacementId, AssetReplacement assetReplacement, String loginId);

    /*
     * DELETE MULTIPLE AssetReplacement RECORDS AT ONE TIME BY Replacement ID LIST
     */
    boolean multipleDelete(List<String> replacementIds);
}

