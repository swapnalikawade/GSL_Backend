/*
**************************************************************************************
* Program Name  : SaveAssetMakeResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To define response structure for saving multiple Asset Make records.
*                 This class holds successfully saved AssetMake records and
*                 duplicate entry messages.
*
* Fields        : saveAssetMake        → List of saved AssetMake entities
*                 dublicateMessages    → List of duplicate entry messages
*
* Functions     : Getters/Setters (Lombok @Data)
*
* Called From   : AssetMakeServiceImpl,
*                 AssetMakeController
*
* Beans Accessed: AssetMake (Entity)
**************************************************************************************
*/

package com.coder.assetmake.model;

import java.util.List;
import lombok.Data;

@Data
public class SaveAssetMakeResponse {

    /**
     * List of AssetMake records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { assetMakeId: "MAKE/2026/001", assetMakeName: "Dell", ... },
     *   { assetMakeId: "MAKE/2026/002", assetMakeName: "HP", ... }
     * ]
     */
    private List<AssetMake> saveAssetMake;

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
