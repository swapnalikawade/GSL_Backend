package com.coder.spare.entry.service;

import java.util.List;

import com.coder.spare.entry.model.SaveToSpareEntryResponse;
import com.coder.spare.entry.model.SpareEntry;

public interface SpareEntryService {

    /*
     * FETCH SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    SpareEntry getSingleSpareEntry(String spareEntryId, String loginId);
    
    /*FETCH ALL SpareEntries*/
    List<SpareEntry>fetchAllSpareEntries();

    /*
     * FETCH ALL SpareEntries BY Login ID
     */
    List<SpareEntry> getAllSpareEntriesByLoginId(String loginId);

    /*
     * SAVE MULTIPLE SpareEntries AT ONE TIME
     * Example: SPARE/2026/001
     */
    SaveToSpareEntryResponse saveAllSpareEntries(List<SpareEntry> spareEntries);

    /*
     * UPDATE SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    SpareEntry update(String spareEntryId, SpareEntry spareEntry, String loginId);

  
    /*
     * DELETE MULTIPLE SpareEntries AT ONE TIME BY Spare Entry ID LIST
     */
    boolean multipleDelete(List<String> spareEntryIds);
}
