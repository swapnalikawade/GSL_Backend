/*
**************************************************************************************
* Program Name  : SaveToAssetAllocationResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Response wrapper class for saving multiple Asset Allocation records.
*                 This class is used to return:
*                 1) Successfully saved AssetAllocation records
*                 2) Duplicate validation messages for skipped records
*
* Fields        : savedAssetAllocations,
*                 duplicateMessages
*
* Called From   : AssetAllocationServiceImpl, AssetAllocationController
* Beans Accessed: AssetAllocation (Entity)
**************************************************************************************
*/
package com.coder.asset.allocation.model;

import java.util.List;
import lombok.Data;

@Data
public class SaveToAssetAllocationResponse {

    /**
     * List of Asset Allocation records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { allocationId: "ALLOC/2026/001", assetName: "Laptop", ... },
     *   { allocationId: "ALLOC/2026/002", assetName: "Printer", ... }
     * ]
     */
    private List<AssetAllocation> savedAssetAllocations;

    /**
     * List of messages for duplicate Asset Allocation entries.
     * 
     * Example:
     * [
     *   "Allocation already exists for Asset Laptop.",
     *   "Allocation already exists for Asset Printer."
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
