/*
**************************************************************************************
* Program Name  : AssetAllocation.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gsl
* SRF No.       :
* Purpose       : Entity class for Asset Allocation module.
*                 This class maps to the database table "asset_allocation"
*                 and stores asset allocation details such as allocation info,
*                 asset details, employee allocation details and tracking status.
*
* 
**************************************************************************************
*/
package com.coder.asset.allocation.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "asset_allocation")
public class AssetAllocation {

    @Id
    private String assetallocationId;

    private String assetallocationCode;
    private LocalDate assetallocationDate;
    private String assetallocationType;

    private String assetallocationRequestedBy;
    private String assetallocationApprovedBy;


    /* ===== Asset Info ===== */

    private String assetallocationAssetId;
    private String assetallocationAssetName;
    private String assetallocationAssetType;

    private String assetallocationAssetMake;
    private String assetallocationModel;
    private String assetallocationSerialNumber;


    /* ===== Employee Info ===== */

    private String assetallocationDepartment;
    private String assetallocationAllocateTo;
    private String assetallocationEmployeeName;
    private String assetallocationLocation;


    /* ===== Allocation Period ===== */

    private LocalDate assetallocationStartDate;
    private LocalDate assetallocationExpectedReturnDate;


    /* ===== Asset Condition ===== */

    private String assetallocationCondition;
    private String assetallocationAcknowledgedBy;
    private LocalDate assetallocationAcknowledgementDate;


    /* ===== Extra ===== */

    private String assetallocationRemarks;


    /* ===== Status ===== */

    private String assetallocationStatus;
    private String loginId;
    
    /* ===== Audit Fields ===== */

    private LocalDate createdDate;
    private LocalDate updatedDate;
}
