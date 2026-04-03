/*
**************************************************************************************
* Program Name  : AssetService.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To declare business operations for Asset Master module.
*
* Description   : This interface defines methods to fetch, save, update and delete
*                 Asset records and supports bulk save and delete operations.
*
* Methods       : getSingleAsset(),
*                 getAllAssetByLoginId(),
*                 saveAllAsset(),
*                 update(),
*                 delete(),
*                 multipleDelete()
*
* Called From   : AssetController
**************************************************************************************
*/

package com.coder.asset.service;

import java.util.List;

import com.coder.asset.model.Asset;
import com.coder.asset.model.SaveAssetResponse;


public interface AssetService {
	
	/* FETCH THE SINGAL Asset BY Asset ID */
	Asset getSingleAsset(String assetId);
	
	/* FETCH ALL ASSET */
	List<Asset> fetchAllAsset();

	/* FETCH ALL Asset BY Login ID */
	List<Asset> getAllAssetByLoginId(String loginId);

	/*
	 * SAVE MULTIPAL Asset AT ONE TIME AND CREATE A EACH Asset ID AUTOMATICALLY 
	 * BY DES,CURRENT YEAR AND NUMBER FOR EXAMPLE DES/2026/001
	 */
	SaveAssetResponse saveAllAsset(List<Asset> asset);
	
	/* UPDATE SINGAL Asset BY Asset ID */
	Asset update(String assetId, Asset asset);

	/* DELETE MULTIPAL asset AT ONE TIME BY Asset ID LIST */
	boolean multipalDelete(List<String>assetIds);
}
