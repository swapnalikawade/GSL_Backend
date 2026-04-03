/*
**************************************************************************************
* Program Name  : AssetReturnService.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gsl
* SRF No.       :
* Purpose       : To define service layer operations for Asset Return module such as
*                 fetch single record, fetch all records login-wise, save multiple
*                 asset return entries with auto-generated IDs, update and delete
*                 asset return records.
*
*
* Functions     : getSingleAssetReturn(),
*                 getAllAssetReturnsByLoginId(),
*                 saveAllAssetReturns(),
*                 update(),
*                 delete(),
*                 multipleDelete()
*
* Called From   : AssetReturnController
* Beans Accessed: AssetReturn (Entity), SaveToAssetReturnResponse (DTO)
**************************************************************************************
*/

package com.coder.assetreturn.service;

import java.util.List;

import com.coder.assetreturn.model.AssetReturn;
import com.coder.assetreturn.model.SaveToAssetReturnResponse;

public interface AssetReturnService {

    /*
     * FETCH SINGLE AssetReturn BY Return Entry ID AND Login ID
     */
    AssetReturn getSingleAssetReturn(String assetreturnEntryId, String loginId);
    
    /*FETCH ALL AssetReturn */
    List<AssetReturn>fetchAllAssetReturn();

    /*
     * FETCH ALL AssetReturns BY Login ID
     */
    List<AssetReturn> getAllAssetReturnsByLoginId(String loginId);

    /*
     * SAVE MULTIPLE AssetReturns AT ONE TIME AND CREATE EACH Return Entry ID AUTOMATICALLY
     * Example: RET/2026/001
     */
    SaveToAssetReturnResponse saveAllAssetReturns(List<AssetReturn> assetReturns);

    /*
     * UPDATE SINGLE AssetReturn BY Return Entry ID AND Login ID
     */
    AssetReturn update(String returnEntryId, AssetReturn assetreturnEntryId, String loginId);

    /*
     * DELETE MULTIPLE AssetReturns AT ONE TIME BY Return Entry ID LIST
     */
    boolean multipleDelete(List<String> returnEntryIds);
}
