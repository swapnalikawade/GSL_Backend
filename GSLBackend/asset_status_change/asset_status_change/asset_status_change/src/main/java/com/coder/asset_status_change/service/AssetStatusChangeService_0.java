/*
**************************************************************************************
* Program Name  : AssetStatusChangeServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To handle business logic for Asset Status Change module such as
*                 Fetch, Save (Auto-ID), Update, Delete and Duplicate validation.
*
* Called From   : AssetStatusChangeController
* Beans Accessed: AssetStatusChangeRepository
**************************************************************************************
*/package com.coder.asset_status_change.service;

import java.util.List;

import com.coder.asset_status_change.model.AssetStatusChange;
import com.coder.asset_status_change.model.SaveToAssetStatusChangeResponse;

public interface AssetStatusChangeService {

    /* ================= FETCH SINGLE ================= */
    AssetStatusChange getSingleAssetStatusChange(String assetStatusChangeId, String loginId);

    /* ================= FETCH ALL BY LOGIN ================= */
    List<AssetStatusChange> getAllAssetStatusChangeByLoginId(String loginId);

    /* ================= FETCH ALL (ADMIN / GLOBAL) ================= */
    List<AssetStatusChange> fetchAllAssetStatusChange();

    /* ================= SAVE MULTIPLE ================= */
    SaveToAssetStatusChangeResponse saveAllAssetStatusChange(List<AssetStatusChange> assetStatusChangeList);

    /* ================= UPDATE ================= */
    AssetStatusChange updateAssetStatusChange(String assetStatusChangeId, String loginId, AssetStatusChange assetStatusChange);

    /* ================= DELETE MULTIPLE ================= */
    boolean deleteMultipleAssetStatusChange(List<String> assetStatusChangeIds);

}