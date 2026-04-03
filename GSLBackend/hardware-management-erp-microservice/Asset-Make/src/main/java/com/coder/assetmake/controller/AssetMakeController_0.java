/*
**************************************************************************************
* Program Name  : AssetMakeController.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To expose REST APIs for Asset Make master module.
*                 This controller handles HTTP requests for fetching,
*                 saving, updating and deleting Asset Make records
*                 login-wise with auto-generated Asset Make IDs.
*
* Fields        : assetMakeId (PK),
*                 assetMakeCode,
*                 assetMakeName,
*                 assetCategory,
*                 supportedAssetTypes,
*                 countryOfOrigin,
*                 website,
*                 supportEmail,
*                 supportContactNo,
*                 description,
*                 assetMakeStatus,
*                 assetMakeCreatedDate,
*                 loginId
*
* Functions     : getSingleAssetMake(),
*                 getAllAssetMakeByLoginId(),
*                 saveAllAssetMake(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* URL Mappings  : /assetMake_service/single/{prefix}/{year}/{code}/{loginId}
*                 /assetMake_service/getAllAssetMakeByLoginId/{loginId}
*                 /assetMake_service/saveAll
*                 /assetMake_service/update/{prefix}/{year}/{code}/{loginId}
*                 /assetMake_service/delete/{prefix}/{year}/{code}/{loginId}
*                 /assetMake_service/delete-multipal-assetmake
*
* Called From   : Angular Frontend / REST Client (Postman)
* Calls To      : AssetMakeService
* Beans Accessed: AssetMake (Entity), assetmake_info (Table)
**************************************************************************************
*/
package com.coder.assetmake.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coder.assetmake.model.AssetMake;
import com.coder.assetmake.model.SaveAssetMakeResponse;
import com.coder.assetmake.service.AssetMakeService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PathVariable;

@RequiredArgsConstructor
@RestController
@RequestMapping("/asset_make_service")
public class AssetMakeController {

    @Autowired
    private  final AssetMakeService assetMakeService;
    
    /* FETCH THE SINGAL DESIGNATION BY DESIGNATION ID AND COMPANY ID*/
	@GetMapping("/single/{prefix}/{year}/{code}")
	public ResponseEntity<?> getAllRecords(
			@PathVariable(name = "prefix") String prefix,
			@PathVariable(name = "year") String year,
			@PathVariable(name = "code") String code
			){
		try {
			String assetMakeId = prefix + "/" + year + "/" + code;
			AssetMake assetMake = assetMakeService.getSingleAssetMake(assetMakeId);
			return new ResponseEntity<AssetMake>(assetMake,HttpStatus.OK);
		}
		catch (NoSuchElementException e) {
		    return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
		}
	}
	
	/* FETCH ALL ASSET MAKE */
	@GetMapping("/fetch-all-asset-make")
	public ResponseEntity<List<AssetMake>> fetchAllRecords(){
		try {
			List<AssetMake> result = assetMakeService.fetchAllAssetMake();
			return new ResponseEntity<List<AssetMake>>(result,HttpStatus.OK);
		}catch(NoSuchElementException e) {
			return new ResponseEntity<List<AssetMake>>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * FETCH ALL DESIGNATION BY COMPANY ID
	 */
	@GetMapping("/getAllAssetMakeByLoginId/{prefix}/{year}/{code}")

	public ResponseEntity<List<AssetMake>> getAllAssetMakeByLoginId(
			@PathVariable(name = "prefix") String prefix,
			@PathVariable(name = "year") String year,
			@PathVariable(name = "code") String code
			){
		try {
			String loginId = prefix +"/"+ year +"/"+ code;
			List<AssetMake> result = assetMakeService.getAllAssetMakeByLoginId(loginId);
			return new ResponseEntity<List<AssetMake>>(result,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<List<AssetMake>>(HttpStatus.NOT_FOUND);
		}
	}
	
	
	/*
	 * SAVE MULTIPAL DESIGNATION AT ONE TIME AND CREATE A EACH DESIGNATION ID AUTOMATICALLY 
	 * BY DES,CURRENT YEAR AND NUMBER FOR EXAMPLE DES/2026/001
	 */
	@PostMapping("/saveAll")
	public ResponseEntity<SaveAssetMakeResponse> saveAllRecords(@RequestBody List<AssetMake> assetMake) {
	    try {
	    	SaveAssetMakeResponse result = assetMakeService.saveAllAssetMake(assetMake);
	        return ResponseEntity.ok(result);
	    } catch (NoSuchElementException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
	}
	
	/*
	 * UPDATE SINGAL DESIGNATION BY DESIGNATION ID AND COMPANY ID
	 */
	@PutMapping("/update/{prefix}/{year}/{code}")
	public ResponseEntity<?> updateRecords(
			@PathVariable(name = "prefix") String prefix,
			@PathVariable(name = "year") String year,
			@PathVariable(name = "code") String code, 
			@RequestBody AssetMake assetMake){
		try {
			String assetMakeId = prefix + "/" + year + "/" + code;
			AssetMake assetMakeDb = assetMakeService.update(assetMakeId,assetMake);
			return new ResponseEntity<AssetMake>(assetMakeDb,HttpStatus.OK);
		}
		catch(NoSuchElementException e) {
			return new ResponseEntity<AssetMake>(HttpStatus.NOT_FOUND);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	 * DELETE MULTIPAL DESIGNATION AT ONE TIME BY oLIST OF DESIGNATION ID
	 */
	@PostMapping("/delete-multipal-assetmake")
	public ResponseEntity<?> deleteMultipalRecords(@RequestBody List<String> assetMakeIds){
		try {
			boolean result = assetMakeService.multipalDelete(assetMakeIds);
			return new ResponseEntity<Boolean>(result,HttpStatus.OK);
		}catch(Exception e){
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
}
