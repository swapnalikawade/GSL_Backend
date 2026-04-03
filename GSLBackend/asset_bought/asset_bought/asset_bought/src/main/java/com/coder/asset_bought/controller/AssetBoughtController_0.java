/*
**************************************************************************************
* Program Name  : AssetBoughtController.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : REST APIs for Asset Bought (Misc Purchase) module.
*
* Description   : Exposes endpoints to:
*                 - Fetch single Asset Bought record login-wise
*                 - Fetch all Asset Bought records login-wise
*                 - Save multiple Asset Bought records with auto-ID generation
*                 - Update Asset Bought record
*                 - Delete single / multiple Asset Bought records
*
* Called From   : Angular Frontend / Postman
* Beans Accessed: AssetBoughtService
**************************************************************************************
*/
package com.coder.asset_bought.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coder.asset_bought.model.AssetBought;
import com.coder.asset_bought.model.SaveToAssetBoughtResponse;
import com.coder.asset_bought.service.AssetBoughtService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset_bought_service")
public class AssetBoughtController {

    @Autowired
    private final AssetBoughtService assetBoughtService;

    /*
     * FETCH SINGLE AssetBought BY MiscPurchaseId AND Login ID
     * Example: /single/MISC/2026/001/user01
     */
    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> getSingleAssetBought(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
            ) {

        try {
            String assetBoughtMiscPurchaseId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;
            
            AssetBought assetBought = assetBoughtService.getSingleAssetBought(assetBoughtMiscPurchaseId, loginId);
            return ResponseEntity.ok(assetBought);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
    @GetMapping("/fetch-all-asset-bought")
    public ResponseEntity<List<AssetBought>> fetchAllRecords(){
    	try {
    		List<AssetBought> result = assetBoughtService.fetchAllAssetBought();
    		return new ResponseEntity<List<AssetBought>>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetBought>>(HttpStatus.NOT_FOUND);
    	}
    }

    
    /*
     * FETCH ALL AssetBought BY Login ID
     * Example: /getAllByLoginId/user01
     */
    @GetMapping("/getAllAssetBoughtByLoginId/{prefix}/{year}/{code}")
    public ResponseEntity<?> getAllAssetBoughtByLoginId(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {
            String loginId = prefix + "/" + year + "/" + code;

            List<AssetBought> result = assetBoughtService.getAllAssetBoughtByLoginId(loginId);

//            if (result.isEmpty()) {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Data Found");
//            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace();  // 🔥 VERY IMPORTANT
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server Error: " + e.getMessage());
        }
    }
    /*
     * SAVE MULTIPLE AssetBought RECORDS
     */
    @PostMapping("/saveAll")
    public ResponseEntity<SaveToAssetBoughtResponse> saveAllRecords(
            @RequestBody List<AssetBought> assetBoughtList) {
    	try {
    		SaveToAssetBoughtResponse result = assetBoughtService.saveAllAssetBought(assetBoughtList);
    		return new ResponseEntity<SaveToAssetBoughtResponse>(result, HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<SaveToAssetBoughtResponse>(HttpStatus.NOT_FOUND);
    	}

    }

    /*
     * UPDATE SINGLE AssetBought BY MiscPurchaseId AND Login ID
     * Example: /update/MISC/2026/001/user01
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> updateRecord(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @RequestBody AssetBought assetBought,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1
            ) {

        try {
            String assetBoughtMiscPurchaseId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 +"/"+ year1 +"/"+ code1;
            
            AssetBought updated = assetBoughtService.update(assetBoughtMiscPurchaseId, assetBought, loginId);
            return new ResponseEntity<AssetBought>(updated, HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    /*
     * DELETE MULTIPLE AssetBought RECORDS AT ONCE
     */
    @PostMapping("/delete-multiple-asset-bought")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> miscPurchaseIds) {
    	try {
    		boolean result = assetBoughtService.multipleDelete(miscPurchaseIds);
    		return new ResponseEntity<Boolean>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<Boolean>(HttpStatus.NOT_FOUND);
    	}

    }
}
