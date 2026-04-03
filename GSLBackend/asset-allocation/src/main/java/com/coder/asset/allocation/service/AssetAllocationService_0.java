/*
**************************************************************************************
* Program Name  : AssetAllocationService.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To define service layer methods for Asset Allocation module.
*                 This interface provides contracts for:
*                 - Fetch single allocation
*                 - Fetch all allocations login-wise
*                 - Save multiple allocations with auto-generated IDs
*                 - Update allocation
*                 - Delete single & multiple allocations
*
* Fields        : allocationId,
*                 loginId
*
* Functions     : getSingleAssetAllocation(),
*                 getAllAssetAllocationsByLoginId(),
*                 saveAllAssetAllocations(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* Called From   : AssetAllocationController
* 
* 
* Implemented By: AssetAllocationServiceImpl
* Beans Accessed: AssetAllocation (Entity)
**************************************************************************************
*/
package com.coder.asset.allocation.service;

import java.util.List;

import com.coder.asset.allocation.model.AssetAllocation;
import com.coder.asset.allocation.model.SaveToAssetAllocationResponse;

public interface AssetAllocationService {

    /* FETCH SINGLE AssetAllocation */
    AssetAllocation getSingleAssetAllocation(String assetallocationId, String loginId);
    
    /*FETCH ALL AssetAllocation*/
    List<AssetAllocation>fetchAllAssetAllocation();

    /* FETCH ALL AssetAllocations */
    List<AssetAllocation> getAllAssetAllocationsByLoginId(String loginId);

    /* SAVE MULTIPLE AssetAllocations */
    SaveToAssetAllocationResponse saveAllAssetAllocations(List<AssetAllocation> assetAllocationList);

    /* UPDATE AssetAllocation */
    AssetAllocation update(String assetallocationId, AssetAllocation assetAllocation, String loginId);


    /* DELETE MULTIPLE AssetAllocations */
    boolean multipalDelete(List<String> assetallocationIds);
    /* FETCH MY ASSETS BY EMPLOYEE LOGIN ID */
    List<AssetAllocation> getMyAssets(String loginId);
}