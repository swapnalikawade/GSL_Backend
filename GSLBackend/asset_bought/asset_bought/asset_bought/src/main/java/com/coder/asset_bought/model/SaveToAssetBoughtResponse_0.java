/*
**************************************************************************************
* Program Name  : SaveToAssetBoughtResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To send response after saving multiple Asset Bought records.
*
* Description   : This response DTO is used to return:
*                 1) Successfully saved AssetBought records
*                 2) Duplicate entry messages which are skipped during save operation
*
* Fields        : savedAssetBought     -> List of saved AssetBought entities
*                 duplicateMessages    -> List of duplicate record messages
*
* Called From   : AssetBoughtController
* Beans Accessed: AssetBought (Entity)
**************************************************************************************
*/
package com.coder.asset_bought.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveToAssetBoughtResponse {

    /**
     * List of Asset Bought records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { miscPurchaseId: "MISC/2026/001", itemName: "Laptop", ... },
     *   { miscPurchaseId: "MISC/2026/002", itemName: "Printer", ... }
     * ]
     */
    private List<AssetBought> savedAssetBought;

    /**
     * List of messages for duplicate Asset Bought entries.
     * 
     * Example:
     * [
     *   "Asset already exists with Invoice No INV-123.",
     *   "Asset already exists with Code AST-009."
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
