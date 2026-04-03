/*
**************************************************************************************
* Program Name  : SaveToAssetReturnResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Response DTO class to return the result of bulk Asset Return save
*                 operation. This class contains the list of successfully saved
*                 Asset Return records and messages for duplicate or skipped entries.
*
* Fields        : savedAssetReturns   → List of AssetReturn records saved successfully
*                 duplicateMessages   → List of messages for duplicate / skipped records
*
* Functions     : Getters / Setters (Lombok @Data)
*
* Called From   : AssetReturnServiceImpl, AssetReturnController
* Beans Accessed: AssetReturn (Entity)
**************************************************************************************
*/

package com.coder.assetreturn.model;

import java.util.List;
import lombok.Data;

@Data
public class SaveToAssetReturnResponse {

    /**
     * List of Asset Return records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { returnEntryId: "RET/2026/001", assetName: "Laptop", ... },
     *   { returnEntryId: "RET/2026/002", assetName: "Printer", ... }
     * ]
     */
    private List<AssetReturn> savedAssetReturns;

    /**
     * List of messages for duplicate Asset Return entries.
     * 
     * Example:
     * [
     *   "Asset return already exists for Allocation ID ALLOC/2026/001",
     *   "Duplicate return entry skipped for Serial No SN-8899"
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
