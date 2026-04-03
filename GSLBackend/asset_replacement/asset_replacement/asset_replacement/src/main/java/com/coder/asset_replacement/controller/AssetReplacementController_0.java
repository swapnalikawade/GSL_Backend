/*
**************************************************************************************
* Program Name  : AssetReplacementController.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : REST APIs for Asset Replacement module.
*                 Provides endpoints for:
*                 - Fetch single Asset Replacement by ID & LoginId
*                 - Fetch all Asset Replacements by LoginId
*                 - Save multiple Asset Replacements with auto ID generation
*                 - Update Asset Replacement records
*                 - Delete single & multiple Asset Replacement records
**************************************************************************************
*/

package com.coder.asset_replacement.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.asset_replacement.model.AssetReplacement;
import com.coder.asset_replacement.model.SaveToAssetReplacementResponse;
import com.coder.asset_replacement.service.AssetReplacementService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset_replacement_service")
public class AssetReplacementController {
	@Autowired
    private final AssetReplacementService assetReplacementService;

    /*
     * FETCH SINGLE AssetReplacement BY Replacement ID AND Login ID
     * Example: /asset-replacement/single/REPL/2026/001/user01
     */
    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> getSingleRecord(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
    ) {
        try {
            String assetReplacementId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;
            AssetReplacement assetReplacement =
                    assetReplacementService.getSingleAssetReplacement(assetReplacementId, loginId);
            return ResponseEntity.ok(assetReplacement);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
    @GetMapping("/fetch-all-call-logging")
    public ResponseEntity<List<AssetReplacement>> fetchAllRecords(){
    	try {
    		List<AssetReplacement> result = assetReplacementService.fetchAllAssetReplacement();
    		return new ResponseEntity<List<AssetReplacement>>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetReplacement>>(HttpStatus.NOT_FOUND);
    	}
    }

    
    /*
     * FETCH ALL AssetReplacement BY Login ID
     * Example: /asset-replacement/all/user01
     */
    @GetMapping("/getAllAssetReplacementByLoginId/{prefix}/{year}/{code}")
    public ResponseEntity<?> getAllAssetReplacementByLoginId(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {
            String loginId = prefix + "/" + year + "/" + code;

            List<AssetReplacement> result =
                    assetReplacementService.getAllAssetReplacementByLoginId(loginId);

            if (result == null || result.isEmpty()) {
                return ResponseEntity.ok(new ArrayList<>());
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 important
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }

    /*
     * SAVE MULTIPLE AssetReplacement RECORDS (AUTO-GENERATE IDs)
     * Example: POST /asset-replacement/saveAll
     */
    @PostMapping("/saveAll")
    public ResponseEntity<?> saveAll(@RequestBody List<AssetReplacement> assetReplacements) {
    	try {
    		SaveToAssetReplacementResponse result = assetReplacementService.saveAllAssetReplacement(assetReplacements);
    		return new ResponseEntity<SaveToAssetReplacementResponse>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<SaveToAssetReplacementResponse>(HttpStatus.NOT_FOUND);
    	}
    }

    /*
     * UPDATE SINGLE AssetReplacement BY Replacement ID AND Login ID
     * Example: PUT /asset-replacement/update/REPL/2026/001/user01
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> update(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody AssetReplacement assetReplacement,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
    ) {
        try {
            String assetReplacementId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;
            
            AssetReplacement updated = assetReplacementService.update(assetReplacementId, assetReplacement, loginId);
            return new ResponseEntity<AssetReplacement>(updated, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /*
     * DELETE MULTIPLE AssetReplacement RECORDS AT ONCE
     */
    @PostMapping("/delete-multiple-assetReplacements")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> replacementIds) {
        boolean result = assetReplacementService.multipleDelete(replacementIds);
        return ResponseEntity.ok(result);
    }
}
