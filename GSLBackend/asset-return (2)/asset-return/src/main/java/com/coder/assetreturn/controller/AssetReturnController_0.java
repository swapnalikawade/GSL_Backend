/*
**************************************************************************************
* Program Name  : AssetReturnController.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gsl
* SRF No.       :
* Purpose       : To expose REST APIs for Asset Return module including
*                 fetching single and multiple asset return records login-wise,
*                 saving multiple asset return entries with auto-generated Return IDs,
*                 updating asset return details and deleting asset return records.
*
* Fields        : assetReturnService
*
* Functions     : getSingle(),
*                 getAllByLoginId(),
*                 saveAll(),
*                 update(),
*                 delete(),
*                 deleteMultiple()
*
* Called From   : Frontend (Angular / Postman / UI)
* Beans Accessed: AssetReturnService, AssetReturn (Entity),
*                 SaveToAssetReturnResponse (DTO)
**************************************************************************************
*/
package com.coder.assetreturn.controller;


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

import com.coder.assetreturn.model.AssetReturn;
import com.coder.assetreturn.model.SaveToAssetReturnResponse;
import com.coder.assetreturn.service.AssetReturnService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset-return")
public class AssetReturnController {

    @Autowired
    private final AssetReturnService assetReturnService;

    /*
     * FETCH SINGLE AssetReturn BY Return Entry ID AND Login ID
     * GET /asset-return/single/RET/2026/001/LOGIN123
     */
    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> getSingleRecord(
            @PathVariable("prefix") String prefix,
            @PathVariable("year") String year,
            @PathVariable("code") String code,
            @PathVariable("prefix1") String prefix1,
            @PathVariable("year1") String year1,
            @PathVariable("code1") String code1) {

        try {

            String assetReturnId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            AssetReturn assetReturn =
                    assetReturnService.getSingleAssetReturn(assetReturnId, loginId);

            return new ResponseEntity<>(assetReturn, HttpStatus.OK);

        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/fetch-all-asset-return")
    public ResponseEntity<List<AssetReturn>> fetchAllRecords(){
    	try {
    		List<AssetReturn> result = assetReturnService.fetchAllAssetReturn();
    		return new ResponseEntity<List<AssetReturn>>(result,HttpStatus.OK);
    	}catch(NoSuchElementException e) {
    		return new ResponseEntity<List<AssetReturn>>(HttpStatus.NOT_FOUND);
    	}
    }
    /*
     * FETCH ALL AssetReturns BY Login ID
     * GET /asset-return/all/{loginId}
     */
    @GetMapping("/all/{prefix}/{year}/{code}")
    public ResponseEntity<?> getAllByLoginId(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {
            String loginId = prefix + "/" + year + "/" + code;

            System.out.println("LOGIN ID = " + loginId); // 🔥 ADD THIS

            List<AssetReturn> result =
                    assetReturnService.getAllAssetReturnsByLoginId(loginId);

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 MUST
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    /*
     * SAVE MULTIPLE AssetReturns AT ONE TIME (AUTO-GENERATE IDs)
     * POST /asset-return/saveAll
     */
    @PostMapping("/saveAll")
    public ResponseEntity<?> saveAll(@RequestBody List<AssetReturn> assetReturns) {
        try {
            SaveToAssetReturnResponse result =
                    assetReturnService.saveAllAssetReturns(assetReturns);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    /*
     * UPDATE SINGLE AssetReturn BY Return Entry ID AND Login ID
     * PUT /asset-return/update/RET/2026/001/LOGIN123
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> update(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1,
            @RequestBody AssetReturn assetReturn
    ) {
        try {
            // Combine to generate IDs
            String assetReturnId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            AssetReturn updated =
                    assetReturnService.update(assetReturnId, assetReturn, loginId);

            return ResponseEntity.ok(updated);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

  

    /*
     * DELETE MULTIPLE AssetReturns BY Return Entry ID LIST
     * POST /asset-return/delete-multiple
     */
    @PostMapping("/delete-multiple")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> returnEntryIds) {
        try {
            boolean result = assetReturnService.multipleDelete(returnEntryIds);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
