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

    /*
     * FETCH SINGLE Asset BY Asset ID AND Login ID
     */
    Asset getSingleAsset(String assetId, String loginId);

    /*
     * FETCH ALL Asset RECORDS BY Login ID
     */
    List<Asset> getAllAssetByLoginId(String loginId);

    /*
     * FETCH ALL Asset (GLOBAL)
     */
    List<Asset> fetchAllAsset();

    /*
     * SAVE MULTIPLE Asset RECORDS AT ONE TIME
     * AND CREATE EACH Asset ID AUTOMATICALLY
     * Example: AST/2026/001
     */
    SaveAssetResponse saveAllAsset(List<Asset> assetList);

    /*
     * UPDATE SINGLE Asset BY Asset ID AND Login ID
     */
    Asset update(String assetId, Asset asset, String loginId);

    /*
     * DELETE SINGLE Asset BY Asset ID AND Login ID
     */
//    boolean delete(String assetId, String loginId);

    /*
     * DELETE MULTIPLE Asset RECORDS AT ONE TIME
     */
    boolean multipleDelete(List<String> assetIds);
}