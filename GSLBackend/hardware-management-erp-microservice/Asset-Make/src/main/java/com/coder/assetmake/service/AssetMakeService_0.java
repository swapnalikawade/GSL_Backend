/*
**************************************************************************************
* Program Name  : AssetMakeService.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To define business service methods for Asset Make master module.
*                 This interface is used to perform CRUD operations, auto-id handling
*                 and duplicate validation for Asset Make records.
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
* Called From   : AssetMakeController
* Implemented By: AssetMakeServiceImpl
* Beans Accessed: AssetMake (Entity)
**************************************************************************************
*/
package com.coder.assetmake.service;

import java.util.List;

import com.coder.assetmake.model.AssetMake;
import com.coder.assetmake.model.SaveAssetMakeResponse;

public interface AssetMakeService {

    /* FETCH SINGLE AssetMake BY AssetMake ID */
    AssetMake getSingleAssetMake(String assetMakeId);
    
    /* FETCH ALL ASSET MAKE */
    List<AssetMake> fetchAllAssetMake();

    /* FETCH ALL AssetMake BY Login ID */
    List<AssetMake> getAllAssetMakeByLoginId(String loginId);

    /*
     * SAVE MULTIPLE AssetMake AT ONE TIME AND CREATE EACH AssetMake ID AUTOMATICALLY
     * Example: MAKE/2026/001
     */
    SaveAssetMakeResponse saveAllAssetMake(List<AssetMake> assetMakeList);

    /* UPDATE SINGLE AssetMake BY AssetMake ID AND Login ID */
    AssetMake update(String assetMakeId, AssetMake assetMake);

    /* DELETE MULTIPLE ASSET MAKE AT ONE TIME BY ASSET MAKE ID LIST */
    boolean multipalDelete(List<String> assetMakeIds);
}
