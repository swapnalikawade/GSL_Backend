/*
**************************************************************************************
* Program Name  : AssetTypeService.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* Purpose       : To define service layer operations for Asset Type master module
*                 such as Fetch, Save, Update and Delete operations.
*
* Called From   : AssetTypeController
* Implemented By: AssetTypeServiceImpl
**************************************************************************************
*/
package com.coder.assettype.service;

import java.util.List;

import com.coder.assettype.model.AssetType;
import com.coder.assettype.model.SaveAssetTypeResponse;

public interface AssetTypeService {

    /* FETCH SINGLE ASSET TYPE BY ASSET TYPE ID */
    AssetType getSingleAssetType(String assetTypeId);
    
    /* FETCH ALL ASSET TYPE */
    List<AssetType> fetchAllAssetType();

    /* FETCH ALL ASSET TYPE BY LOGIN ID */
    List<AssetType> getAllAssetTypeByLoginId(String loginId);

    /*
     * SAVE MULTIPLE ASSET TYEP AT ONE TIME
     * AND AUTOMATICALLY CREATE ASSET TYPE ID: ATY/2026/001
     */
    SaveAssetTypeResponse saveAllAssetType(List<AssetType> assetTypeList);

    /* UPDATE SINGLE ASSET TYPE BY ASSET ID */
    AssetType update(String assetTypeId, AssetType assetType);

    /* DELETE MULTIPLE AssetType AT ONE TIME BY AssetType ID LIST */
    boolean multipleDelete(List<String> assetTypeIds);
}