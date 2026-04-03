/*
**************************************************************************************
* Program Name  : AssetController.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : REST APIs for Asset Master module.
*
* Description   : This controller exposes APIs for:
*                 - Fetch single Asset
*                 - Fetch all Assets login-wise
*                 - Save multiple Assets
*                 - Update Asset
*                 - Delete single / multiple Assets
*
* URL Mapping   : /asset
**************************************************************************************
*/

package com.coder.asset.controller;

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

import com.coder.asset.model.Asset;
import com.coder.asset.model.SaveAssetResponse;
import com.coder.asset.service.AssetService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
	@RestController
	@RequestMapping("/asset_service")
	public class AssetController {

	    @Autowired
	    private final AssetService assetService;
	/// * FETCH THE SINGAL Asset BY Asset ID AND asset ID
//		 */
	    @GetMapping("/single/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
	    public ResponseEntity<?> getAllRecords(
	            @PathVariable String prefix,
	            @PathVariable String year,
	            @PathVariable String code,
	            @PathVariable String prefix1,
	            @PathVariable String year1,
	            @PathVariable String code1
	    ) {
	        try {
	            String assetId = prefix + "/" + year + "/" + code;
	            String loginId = prefix1 + "/" + year1 + "/" + code1;

	            Asset asset = assetService.getSingleAsset(assetId, loginId);

	            return new ResponseEntity<>(asset, HttpStatus.OK);
	        } catch (NoSuchElementException e) {
	            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	        }
	    }
		
		@GetMapping("/fetch-all-asset")
	    public ResponseEntity<List<Asset>> fetchAllRecords(){
	    	try {
	    		List<Asset> result = assetService.fetchAllAsset();
	    		return new ResponseEntity<List<Asset>>(result,HttpStatus.OK);
	    	}catch(NoSuchElementException e) {
	    		return new ResponseEntity<List<Asset>>(HttpStatus.NOT_FOUND);
	    	}
	    }
		/*
		 * FETCH ALL Asset BY asset ID
		 */
		@GetMapping("/getAllAssetByLoginId/{prefix}/{year}/{code}")
		public ResponseEntity<List<Asset>> getAllAssetByLoginId(
		        @PathVariable String prefix,
		        @PathVariable String year,
		        @PathVariable String code
		) {
		    try {
		        String loginId = prefix + "/" + year + "/" + code;

		        List<Asset> result = assetService.getAllAssetByLoginId(loginId);

		        return new ResponseEntity<>(result, HttpStatus.OK);
		    } catch (NoSuchElementException e) {
		        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		    }
		}
		
		/*
		 * SAVE MULTIPAL Asset AT ONE TIME AND CREATE A EACH asset ID AUTOMATICALLY 
		 * BY DES,CURRENT YEAR AND NUMBER FOR EXAMPLE DES/2026/001a
		 */
		@PostMapping("/saveAll")
		public ResponseEntity<SaveAssetResponse> saveAllRecords(@RequestBody List<Asset> assets) {
		    try {
		    	SaveAssetResponse result = assetService.saveAllAsset(assets);
		        return ResponseEntity.ok(result);
		    } catch (NoSuchElementException e) {
		        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		    } catch (Exception e) {
		        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		    }
		}
		
		/*
		 * UPDATE SINGAL Asset BY Asset ID AND Login ID
		 */
		@PutMapping("/update/{prefix}/{year}/{code}/{prefix1}/{year1}/{code1}")
		public ResponseEntity<?> updateRecords(
		        @PathVariable String prefix,
		        @PathVariable String year,
		        @PathVariable String code,
		        @RequestBody Asset asset,
		        @PathVariable String prefix1,
		        @PathVariable String year1,
		        @PathVariable String code1
		) {
		    try {
		        String assetId = prefix + "/" + year + "/" + code;
		        String loginId = prefix1 + "/" + year1 + "/" + code1;

		        Asset assetdb = assetService.update(assetId, asset, loginId);

		        return new ResponseEntity<>(assetdb, HttpStatus.OK);
		    } catch (NoSuchElementException e) {
		        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		    }
		}
		
//		/*
//		 * DELETE SINGAL Asset BY asset ID AND Asset ID
//		 */
//		@DeleteMapping("/delete/{prefix}/{year}/{code}/{loginId}")
//		public ResponseEntity<?> deleteRecords(
//				@PathVariable(name = "prefix") String prefix,
//				@PathVariable(name = "year") String year,
//				@PathVariable(name = "code") String code,
//				@PathVariable(name = "loginId") String loginId
//				){
//			try {
//				String assetId = prefix + "/" + year + "/" + code;
//				boolean result = assetService.delete(assetId, loginId);
//				return new ResponseEntity<Boolean>(result,HttpStatus.OK);
//			}
//			catch(NoSuchElementException e) {
//				return new ResponseEntity<Boolean>(HttpStatus.NOT_FOUND);
//			}
//			catch(Exception e) {
//				return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
//			}
//		}
//		
		/*
		 * DELETE MULTIPAL asset AT ONE TIME BY oLIST OF Asset ID
		 */
		@PostMapping("/delete-multipal-asset")
		public ResponseEntity<?> deleteMultipalRecords(@RequestBody List<String> assetIds){
			try {
				boolean result = assetService.multipleDelete(assetIds);
				return new ResponseEntity<Boolean>(result,HttpStatus.OK);
			}catch(Exception e){
				return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
			}
		}
		
	

}
