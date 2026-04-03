/*
**************************************************************************************
* Program Name  : SaveAssetResponse.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To hold response of bulk Asset save operation.
*
* Description   : This model class is used to return:
*                 1) List of successfully saved Asset records
*                 2) List of duplicate record messages which are skipped
*
* Fields        : saveAsset          -> List of saved Asset entities
*                 dublicateMessages  -> List of duplicate record messages
*
* Called From   : AssetServiceImpl
**************************************************************************************
*/
package com.coder.asset.model;

import java.util.List;
import lombok.Data;

@Data
public class SaveAssetResponse {

    private List<Asset> savedAssets;
    private List<String> duplicateMessages;
}