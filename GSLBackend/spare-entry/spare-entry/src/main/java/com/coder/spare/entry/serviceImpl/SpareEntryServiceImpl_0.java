/*
**************************************************************************************
* Program Name  : SpareEntryServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To implement business logic for Spare Entry module such as
*                 Fetch, Save (bulk with auto Spare Entry ID generation),
*                 Update and Delete (single & bulk) with duplicate validation.
*
* Fields        : spareEntryId (PK),
*                 spareEntryCode,
*                 entryDate,
*                 entryType,
*                 callId,
*                 assetId,
*                 clientName,
*                 engineerName,
*                 department,
*                 spareEntryStatus,
*                 status,
*                 spareCategory,
*                 spareName,
*                 compatibleAssetType,
*                 quantityUsed,
*                 unit,
*                 serialNumber,
*                 warrantyApplicable,
*                 remarks,
*                 unitCost,
*                 totalCost,
*                 stockAvailable,
*                 stockAfterEntry,
*                 loginId
*
* Functions     : getSingleSpareEntry(),
*                 getAllSpareEntriesByLoginId(),
*                 saveAllSpareEntries(),
*                 update(),
*                 delete(),
*                 multipleDelete()
*
* Called From   : SpareEntryController
* Beans Accessed: SpareEntryRepository, SpareEntry (Entity)
**************************************************************************************
*/
package com.coder.spare.entry.serviceImpl;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.spare.entry.model.SaveToSpareEntryResponse;
import com.coder.spare.entry.model.SpareEntry;
import com.coder.spare.entry.repository.SpareEntryRepository;
import com.coder.spare.entry.service.SpareEntryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SpareEntryServiceImpl implements SpareEntryService {

    @Autowired
    private final SpareEntryRepository spareEntryRepository;

    /*
     * FETCH SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    @Override
    public SpareEntry getSingleSpareEntry(String spareEntryId, String loginId) {
        Optional<SpareEntry> spareEntryOp =
                spareEntryRepository.findBySpareEntryIdAndLoginId(spareEntryId, loginId);

        if (spareEntryOp.isEmpty()) {
            throw new NoSuchElementException("Spare Entry record does not exist!");
        }
        return spareEntryOp.get();
    }
    /*
     * FETCH all SpareEntries  records from database
     */
    @Override
	public List<SpareEntry> fetchAllSpareEntries() {
		// TODO Auto-generated method stub
		return  spareEntryRepository.findAll();
	}

    /*
     * FETCH ALL SpareEntries BY Login ID
     */
    @Override
    public List<SpareEntry> getAllSpareEntriesByLoginId(String loginId) {

        System.out.println("LOGIN ID FROM API: " + loginId);

        List<SpareEntry> list = spareEntryRepository.findAllByLoginId(loginId);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }

    /*
     * SAVE MULTIPLE SpareEntries AT ONE TIME AND AUTO-GENERATE Spare Entry ID
     * Example: SPARE/2026/001
     */
    @Override
    public SaveToSpareEntryResponse saveAllSpareEntries(List<SpareEntry> spareEntries) {

        String prefix = "SPARE";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<SpareEntry> savedSpareEntries = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                spareEntryRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // SPARE/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (SpareEntry s : spareEntries) {

            Optional<SpareEntry> exists =
                    spareEntryRepository.checkDuplicateRecords(
                            s.getSpareEntryassetId(),
                            s.getSpareEntryName(),
                            s.getSpareEntryDate(),
                            s.getLoginId()
                    );

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Duplicate spare entry for Call ID " + s.getSpareEntryassetId() +
                        " and Spare " + s.getSpareEntryName()
                );
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            s.setSpareEntryId(idPrefix + formattedNumber);
            s.setCreatedDate(java.time.LocalDate.now());
            savedSpareEntries.add(s);
        }

        List<SpareEntry> saved = spareEntryRepository.saveAll(savedSpareEntries);

        SaveToSpareEntryResponse response = new SaveToSpareEntryResponse();
        response.setSavedSpareEntries(saved);
        response.setDuplicateMessages(duplicateMessages);

        return response;
    }

    /*
     * UPDATE SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    
    @Override
    public SpareEntry update(String spareEntryId, SpareEntry spareEntry, String loginId) {

        Optional<SpareEntry> spareEntryOp =
                spareEntryRepository.findBySpareEntryIdAndLoginId(spareEntryId, loginId);

        if (spareEntryOp.isEmpty()) {
            throw new NoSuchElementException("Spare Entry record does not exist!");
        }

        SpareEntry db = spareEntryOp.get();

        db.setSpareEntryCode(spareEntry.getSpareEntryCode());
        db.setSpareEntryDate(spareEntry.getSpareEntryDate());
        db.setSpareEntryType(spareEntry.getSpareEntryType());

        db.setSpareEntryassetId(spareEntry.getSpareEntryassetId());
        db.setSpareEntryclientName(spareEntry.getSpareEntryclientName());
        db.setSpareEntryengineerName(spareEntry.getSpareEntryengineerName());
        db.setDepartment(spareEntry.getDepartment());

        db.setSpareEntryCategory(spareEntry.getSpareEntryCategory());
        db.setSpareEntryName(spareEntry.getSpareEntryName());

        db.setSpareEntryquantityUsed(spareEntry.getSpareEntryquantityUsed());
        db.setSpareEntryunit(spareEntry.getSpareEntryunit());

        db.setSpareEntryserialNumber(spareEntry.getSpareEntryserialNumber());
        db.setSpareEntrywarrantyApplicable(spareEntry.getSpareEntrywarrantyApplicable());
        db.setSpareEntryremarks(spareEntry.getSpareEntryremarks());

        db.setSpareEntryunitCost(spareEntry.getSpareEntryunitCost());
        db.setSpareEntrytotalCost(spareEntry.getSpareEntrytotalCost());

        db.setSpareEntrystockAvailable(spareEntry.getSpareEntrystockAvailable());
        db.setSpareEntrystockAfterEntry(spareEntry.getSpareEntrystockAfterEntry());

        db.setSpareEntryStatus(spareEntry.getSpareEntryStatus());
        /*===== updated date set===== */

        db.setUpdatedDate(java.time.LocalDate.now());      

        db.setLoginId(loginId);

        return spareEntryRepository.saveAndFlush(db);
    }


    /*
     * DELETE MULTIPLE SpareEntries AT ONE TIME BY Spare Entry ID LIST
     */
    @Override
    public boolean multipleDelete(List<String> spareEntryIds) {
        spareEntryRepository.deleteAllById(spareEntryIds);
        return true;
    }
}
