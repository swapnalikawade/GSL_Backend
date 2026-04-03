
/*
**************************************************************************************
* Program Name  : AssetStatusChangeController.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : REST APIs for Asset Status Change module.
*
* Description   : This controller exposes REST endpoints to manage Asset Status Change
*                 records such as Create, Fetch (Single & All), Update and Delete.
*                 It supports auto-generation of Status Change IDs, duplicate validation,
*                 and login-wise data handling.
*
* Endpoints     :
*   - GET    /asset-status-change/single/{prefix}/{year}/{code}/{loginId}
*   - GET    /asset-status-change/all/{loginId}
*   - POST   /asset-status-change/saveAll
*   - PUT    /asset-status-change/update/{prefix}/{year}/{code}/{loginId}
*   - DELETE /asset-status-change/delete/{prefix}/{year}/{code}/{loginId}
*   - POST   /asset-status-change/delete-multiple
*
* Called From   : Frontend (Angular UI / Postman)
* Calls To      : AssetStatusChangeService
* Beans Used    : AssetStatusChangeService
**************************************************************************************
*/
package com.coder.asset_status_change.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.asset_status_change.model.AssetStatusChange;
import com.coder.asset_status_change.model.SaveToAssetStatusChangeResponse;
import com.coder.asset_status_change.service.AssetStatusChangeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset-status-change")
public class AssetStatusChangeController {

    @Autowired
    private final AssetStatusChangeService assetStatusChangeService;

    /*
     * FETCH SINGLE Asset Status Change BY StatusChangeId AND LoginId
     * Example URL:
     * GET /asset-status-change/single/ASC/2026/001/LOGIN123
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
            String assetStatusChangeId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;
            AssetStatusChange assetStatusChange = assetStatusChangeService.getSingleAssetStatusChange(assetStatusChangeId, loginId);
            return new ResponseEntity<AssetStatusChange>(assetStatusChange, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
    @GetMapping("/fetch-all-asset-status-change")
    public ResponseEntity<List<AssetStatusChange>> fetchAllRecords(){
    	try {
    		List<AssetStatusChange> result = assetStatusChangeService.fetchAllAssetStatusChange();
    		return new ResponseEntity<List<AssetStatusChange>>(HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetStatusChange>>(HttpStatus.NOT_FOUND);
    	}
    }
    /*
     * FETCH ALL Asset Status Change BY LoginId
     * GET /asset-status-change/all/{loginId}
     */
    @GetMapping("/getAllAssetStatusChangeByLoginId/{prefix}/{year}/{code}")
    public ResponseEntity<List<AssetStatusChange>> getAllAssetStatusChangeByLoginId(
    		@PathVariable String prefix,
    		@PathVariable String year,
    		@PathVariable String code
    		) {
    	try {
    		String loginId = prefix + "/" + year + "/" + code;
    		List<AssetStatusChange> result = assetStatusChangeService.getAllAssetStatusChangeByLoginId(loginId);
    		return new ResponseEntity<List<AssetStatusChange>>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetStatusChange>>(HttpStatus.NOT_FOUND);
    	}

    }

    /*
     * SAVE MULTIPLE Asset Status Change
     * POST /asset-status-change/save
     */
    @PostMapping("/saveAll")
    public ResponseEntity<SaveToAssetStatusChangeResponse> saveAll(
            @RequestBody List<AssetStatusChange> assetStatusChangeList) {
    	try {
    		SaveToAssetStatusChangeResponse result = assetStatusChangeService.saveAllAssetStatusChange(assetStatusChangeList);
    		return new ResponseEntity<SaveToAssetStatusChangeResponse>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<SaveToAssetStatusChangeResponse>(HttpStatus.NOT_FOUND);
    	}

    }

    /*
     * UPDATE SINGLE Asset Status Change
     * PUT /asset-status-change/update/ASC/2026/001/LOGIN123
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> update(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody AssetStatusChange request,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1) {

        try {
            String assetStatusChangeId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            AssetStatusChange updated =
                    assetStatusChangeService.updateAssetStatusChange(
                            assetStatusChangeId, loginId, request);

            return ResponseEntity.ok(updated);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    /*
     * DELETE MULTIPLE Asset Status Change
     * POST /asset-status-change/delete-multiple-assetStatusChange
     */
    @PostMapping("/delete-multiple")
    public ResponseEntity<Boolean> deleteMultiple(@RequestBody List<String> ids) {

        boolean result =
                assetStatusChangeService.deleteMultipleAssetStatusChange(ids);

        return ResponseEntity.ok(result);
    }

    
}
