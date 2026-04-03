/*
**************************************************************************************
* Program Name  : SaveToAssetStatusChangeResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Response wrapper class for Asset Status Change module.
*                 Used to return list of successfully saved AssetStatusChange records
*                 along with duplicate validation messages.
*
* Fields        : savedAssetStatusChange,
*                 duplicateMessages
*
* Called From   : AssetStatusChangeServiceImpl, AssetStatusChangeController
* Beans Accessed: AssetStatusChange (Entity)
**************************************************************************************
*/
package com.coder.asset_status_change.model;

import java.util.List;

import lombok.Data;

@Data
public class SaveToAssetStatusChangeResponse {

    /**
     * List of Asset Status Change records which are successfully saved in database.
     *
     * Example:
     * [
     *   { statusChangeId: "ASC/2026/001", assetName: "Laptop", newStatus: "Under Repair", ... },
     *   { statusChangeId: "ASC/2026/002", assetName: "Printer", newStatus: "Replaced", ... }
     * ]
     */
    private List<AssetStatusChange> savedAssetStatusChange;

    /**
     * List of messages for duplicate Asset Status Change entries.
     *
     * Example:
     * [
     *   "Status change already exists for Asset ID ASSET-101.",
     *   "Duplicate status change request for ASSET-102."
     * ]
     *
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
