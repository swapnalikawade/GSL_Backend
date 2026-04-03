/*
**************************************************************************************
* Program Name  : SpareEntryController.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gsl
* SRF No.       : 
* Purpose       : To expose REST APIs for Spare Entry module such as
*                 Fetch (single/all), Save (bulk), Update and Delete
*                 (single & bulk).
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
* Functions     : getSingle(),
*                 getAllByLoginId(),
*                 saveAll(),
*                 update(),
*                 delete(),
*                 deleteMultiple()
*
* Called From   : Fronted (Angular UI / API Client)
* Beans Accessed: SpareEntryService, SpareEntry (Entity)
**************************************************************************************
*/

package com.coder.spare.entry.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coder.spare.entry.model.SaveToSpareEntryResponse;
import com.coder.spare.entry.model.SpareEntry;
import com.coder.spare.entry.service.SpareEntryService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/spare_entry_service")
public class SpareEntryController {

    @Autowired
    private final SpareEntryService spareEntryService;

    /*
     * FETCH SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> getSingle(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
    ) {
        try {

            String spareEntryId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            SpareEntry spareEntry =
                    spareEntryService.getSingleSpareEntry(spareEntryId, loginId);

            return ResponseEntity.ok(spareEntry);

        } catch (NoSuchElementException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    /*
     * FETCH ALL SpareEntries BY Login ID
     */
    @GetMapping("/all/{prefix}/{year}/{code}")
    public ResponseEntity<?> getAllByLoginId(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {

            String loginId = prefix + "/" + year + "/" + code;

            List<SpareEntry> result =
                    spareEntryService.getAllSpareEntriesByLoginId(loginId);

            return ResponseEntity.ok(result);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
 
    /*
     * SAVE MULTIPLE SpareEntries AT ONE TIME (AUTO-GENERATE IDs)
     */
    @PostMapping("/saveAll")
    public ResponseEntity<?> saveAll(@RequestBody List<SpareEntry> spareEntries) {
        try {
            SaveToSpareEntryResponse result =
                    spareEntryService.saveAllSpareEntries(spareEntries);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /*
     * UPDATE SINGLE SpareEntry BY Spare Entry ID AND Login ID
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> update(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1,
            @RequestBody SpareEntry spareEntry
    ) {
        try {

            String spareEntryId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            SpareEntry updated =
                    spareEntryService.update(spareEntryId, spareEntry, loginId);

            return ResponseEntity.ok(updated);

        } catch (NoSuchElementException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /*
     * DELETE MULTIPLE SpareEntries BY Spare Entry ID LIST
     */
    @PostMapping("/delete-multiple")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> spareEntryIds) {
        try {
            boolean result = spareEntryService.multipleDelete(spareEntryIds);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}