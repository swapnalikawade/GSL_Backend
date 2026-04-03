/*
**************************************************************************************
* Program Name  : SaveToSpareEntryResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To send response after saving Spare Entry records including
*                 successfully saved entries and duplicate info.
*
* Fields        : savedSpareEntries,
*                 duplicateMessages
*
* Notes         : This DTO is used to return bulk save result for
*                 Spare Entry module.
*
* Called From   : SpareEntryServiceImpl, SpareEntryController
* Beans Accessed: SpareEntry (Entity)
**************************************************************************************
*/

package com.coder.spare.entry.model;

import java.util.List;
import lombok.Data;

@Data
public class SaveToSpareEntryResponse {

    /**
     * List of Spare Entry records which are successfully saved in database.
     * 
     * Example:
     * [
     *   { spareEntryId: "SPARE/2026/001", spareName: "Fan Belt", ... },
     *   { spareEntryId: "SPARE/2026/002", spareName: "Bearing", ... }
     * ]
     */
    private List<SpareEntry> savedSpareEntries;

    /**
     * List of messages for duplicate Spare Entry records.
     * 
     * Example:
     * [
     *   "Spare entry already exists for Call ID CALL-1001",
     *   "Duplicate spare entry skipped for Serial No SN-7788"
     * ]
     * 
     * These records are skipped and not saved again.
     */
    private List<String> duplicateMessages;
}
