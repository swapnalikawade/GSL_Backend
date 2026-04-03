/*
**************************************************************************************
* Program Name  : AssetTypeController.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To expose REST APIs for Asset Type master module.
*                 Handles Fetch, Save, Update and Delete operations for Asset Types.
*
* Fields        : assetTypeService
*
* Functions     : getSingleAssetType(),
*                 getAllAssetTypeByLoginId(),
*                 saveAllRecords(),
*                 updateRecords(),
*                 deleteRecords(),
*                 deleteMultipalRecords()
*
* Called From   : Frontend (Angular / Postman)
* Calls To      : AssetTypeService
**************************************************************************************
*/

package com.coder.assettype.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coder.assettype.model.AssetType;
import com.coder.assettype.model.SaveAssetTypeResponse;
import com.coder.assettype.service.AssetTypeService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset_type_service")
public class AssetTypeController {

    @Autowired
    private final AssetTypeService assetTypeService;

    /*
     **********************************************************************************
     * API Name   : GET Single AssetType
     * URL        : /assetType_service/single/{prefix}/{year}/{code}/{loginId}
     * Example    : /assetType_service/single/ATY/2026/001/LOGIN123
     * Purpose    : Fetch single AssetType by AssetTypeId and LoginId.
     **********************************************************************************
     */
    @GetMapping("/single/{prefix}/{year}/{code}")
    public ResponseEntity<?> getSingleAssetType(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code
    ) {
        try {
            String assetTypeId = prefix + "/" + year + "/" + code;
            AssetType assetType = assetTypeService.getSingleAssetType(assetTypeId);
            return ResponseEntity.ok(assetType);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
    /* http://localhost:8300/asset_type_service/fetch-all-asset-type  */
    
    @GetMapping("/fetch-all-asset-type")
    public ResponseEntity<List<AssetType>> fetchAllRecords(){
    	try {
    		List<AssetType> result = assetTypeService.fetchAllAssetType();
    		return new ResponseEntity<List<AssetType>>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetType>>(HttpStatus.NOT_FOUND);
    	}
    }

    /*
     **********************************************************************************
     * API Name   : GET All AssetTypes
     * URL        : /assetType_service/getAllAssetTypeByLoginId/{loginId}
     * Example    : /assetType_service/getAllAssetTypeByLoginId/LOGIN123
     * Purpose    : Fetch all AssetType records login-wise.
     * url : http://localhost:8300/asset_type_service/getAllAssetTypeByLoginId/EMP/2026/001
     **********************************************************************************
     */
    
    @GetMapping("/getAllAssetTypeByLoginId/{prefix}/{year}/{code}")
    public ResponseEntity<List<AssetType>> getAllAssetTypeByLoginId(
    		@PathVariable String prefix,
    		@PathVariable String year,
    		@PathVariable String code
    		) {
    	String loginId = prefix +"/"+ year +"/"+ code;
        List<AssetType> result = assetTypeService.getAllAssetTypeByLoginId(loginId);
        return ResponseEntity.ok(result);
    }

    /*
     **********************************************************************************
     * API Name   : SAVE Multiple AssetTypes
     * URL        : /assetType_service/saveAll
     * Method     : POST
     * Purpose    : Save multiple AssetType records with auto-generated IDs.
     * url : http://localhost:8300/asset_type_service/saveAll
     **********************************************************************************
     */
    @PostMapping("/saveAll")
    public ResponseEntity<SaveAssetTypeResponse> saveAllRecords(@RequestBody List<AssetType> assetTypes) {
        SaveAssetTypeResponse result = assetTypeService.saveAllAssetType(assetTypes);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    /*
     **********************************************************************************
     * API Name   : UPDATE AssetType
     * URL        : /assetType_service/update/{prefix}/{year}/{code}/{loginId}
     * Method     : PUT
     * Purpose    : Update single AssetType record by AssetTypeId and LoginId.
     **********************************************************************************
     */
    @PutMapping("/update/{prefix}/{year}/{code}")
    public ResponseEntity<?> updateRecords(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody AssetType assetType
    ) {
        try {
            String assetTypeId = prefix + "/" + year + "/" + code;
            AssetType updated = assetTypeService.update(assetTypeId, assetType);
            return ResponseEntity.ok(updated);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    /*
     **********************************************************************************
     * API Name   : DELETE Multiple AssetTypes
     * URL        : /assetType_service/delete-multipal-assetType
     * Method     : POST
     * Purpose    : Delete multiple AssetType records at one time.
     **********************************************************************************
     */
    @PostMapping("/delete-multipal-assetType")
    public ResponseEntity<?> deleteMultipalRecords(@RequestBody List<String> assetTypeIds) {
        boolean result = assetTypeService.multipleDelete(assetTypeIds);
        return ResponseEntity.ok(result);
    }
}
