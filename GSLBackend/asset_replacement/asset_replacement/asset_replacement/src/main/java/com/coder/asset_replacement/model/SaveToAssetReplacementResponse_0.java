/*
**************************************************************************************
* Program Name  : SaveToAssetReplacementResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : DTO class to hold response after saving multiple Asset Replacement
*                 records, including successfully saved records and duplicate messages.
*
* Fields        : savedAssetReplacement,
*                 duplicateMessages
*
* Used In       : AssetReplacementController, AssetReplacementServiceImpl
* Related Entity: AssetReplacement
**************************************************************************************
*/
package com.coder.asset_replacement.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveToAssetReplacementResponse {

    /**
     * List of Asset Replacement records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { replacementId: "REPL/2026/001", oldAssetName: "Laptop", ... },
     *   { replacementId: "REPL/2026/002", oldAssetName: "Printer", ... }
     * ]
     */
    private List<AssetReplacement> savedAssetReplacement;

    /**
     * List of messages for duplicate Asset Replacement entries.
     * 
     * Example:
     * [
     *   "Replacement already exists for Call ID CALL-101.",
     *   "Replacement already exists for Call ID CALL-102."
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
