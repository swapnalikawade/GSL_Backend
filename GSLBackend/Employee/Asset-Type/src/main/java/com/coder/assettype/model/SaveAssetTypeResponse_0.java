/*
**************************************************************************************
* Program Name  : SaveAssetTypeResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Response wrapper for saving Asset Type master records.
* Called From   : AssetTypeServiceImpl
* Beans Accessed: AssetType
**************************************************************************************
*/
package com.coder.assettype.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveAssetTypeResponse {

    /**
     * List of AssetMake records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { assetMakeId: "MAKE/2026/001", assetMakeName: "Dell", ... },
     *   { assetMakeId: "MAKE/2026/002", assetMakeName: "HP", ... }
     * ]
     */
    private List<AssetType> saveAssetType;

    /**
     * List of messages for duplicate AssetMake entries.
     * 
     * Example:
     * [
     *   "Already create the Dell AssetMake.",
     *   "Already create the HP AssetMake."
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> dublicateMessages;
}
