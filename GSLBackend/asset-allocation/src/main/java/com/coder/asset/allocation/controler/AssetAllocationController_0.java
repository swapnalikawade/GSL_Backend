
/*
**************************************************************************************
* Program Name  : AssetAllocationController.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To expose REST APIs for Asset Allocation module.
*                 This controller handles:
*                 - Fetch single allocation record
*                 - Fetch all allocations login-wise
*                 - Save multiple allocations with auto-generated IDs
*                 - Update allocation
*                 - Delete single & multiple allocations
*
* Fields        : allocationId,
*                 loginId
*
* Functions     : getSingleRecord(),
*                 getAllByLoginId(),
*                 saveAll(),
*                 update(),
*                 delete(),
*                 deleteMultiple()
*
* Called From   : Frontend (Angular)
* Beans Accessed: AssetAllocationService, AssetAllocation (Entity)
**************************************************************************************
*/
package com.coder.asset.allocation.controler;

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

import com.coder.asset.allocation.model.AssetAllocation;
import com.coder.asset.allocation.model.SaveToAssetAllocationResponse;
import com.coder.asset.allocation.service.AssetAllocationService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset-allocation")
public class AssetAllocationController {

    @Autowired
    private final AssetAllocationService assetAllocationService;

    /*
     * FETCH SINGLE AssetAllocation BY Allocation ID AND Login ID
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

            String allocationId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            AssetAllocation assetAllocation =
                    assetAllocationService.getSingleAssetAllocation(allocationId, loginId);

            return new ResponseEntity<>(assetAllocation, HttpStatus.OK);

        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /*
     * FETCH ALL AssetAllocations BY Login ID
     */
    @GetMapping("/all/{prefix}/{year}/{code}")
    public ResponseEntity<?> getAllRecords(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code) {

        try {

            String allocationId = prefix + "/" + year + "/" + code;

            List<AssetAllocation> result =
                    assetAllocationService.getAllAssetAllocationsByLoginId(allocationId);

            return ResponseEntity.ok(result);

            
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    
  @GetMapping("/fetch-all-asset-allcation")
    	    public ResponseEntity<List<AssetAllocation>> fetchAllRecords(){
    	    	try {
    	    		List<AssetAllocation> result = assetAllocationService.fetchAllAssetAllocation();
    	    		return new ResponseEntity<List<AssetAllocation>>(result,HttpStatus.OK);
    	    	}catch(NoSuchElementException e) {
    	    		return new ResponseEntity<List<AssetAllocation>>(HttpStatus.NOT_FOUND);
    	    	}
    	    }
    /*
     * SAVE MULTIPLE AssetAllocations AT ONE TIME (AUTO-GENERATE IDs)
     */
    @PostMapping("/saveAll")
    public ResponseEntity<?> saveAll(@RequestBody List<AssetAllocation> assetAllocations) {
        try {
            SaveToAssetAllocationResponse result =
                    assetAllocationService.saveAllAssetAllocations(assetAllocations);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /*
     * UPDATE SINGLE AssetAllocation BY Allocation ID AND Login ID
     */
    /*
     * UPDATE ASSET ALLOCATION
     */
    @PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
    public ResponseEntity<?> update(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code,
            @PathVariable String prefix1,
            @PathVariable String year1,
            @PathVariable String code1,
            @RequestBody AssetAllocation assetAllocation) {

        try {

            String allocationId = prefix + "/" + year + "/" + code;
            String loginId = prefix1 + "/" + year1 + "/" + code1;

            AssetAllocation updated =
                    assetAllocationService.update(allocationId, assetAllocation, loginId);

            return ResponseEntity.ok(updated);

        } catch (NoSuchElementException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
   
    /*
     * DELETE MULTIPLE AssetAllocations BY Allocation ID LIST
     */
    @PostMapping("/delete-multiple")
    public ResponseEntity<?> deleteMultiple(@RequestBody List<String> allocationIds) {
        try {
            boolean result = assetAllocationService.multipalDelete(allocationIds);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    /*
     * FETCH MY ASSETS (EMPLOYEE BASED)
     */
    @GetMapping("/my-assets/{prefix}/{year}/{code}")
    public ResponseEntity<List<AssetAllocation>> getMyAssets(
            @PathVariable String prefix,
            @PathVariable String year,
            @PathVariable String code
    ) {
        String loginId = prefix + "/" + year + "/" + code;

        List<AssetAllocation> list = assetAllocationService.getMyAssets(loginId);

        return ResponseEntity.ok(list);
    }
}
