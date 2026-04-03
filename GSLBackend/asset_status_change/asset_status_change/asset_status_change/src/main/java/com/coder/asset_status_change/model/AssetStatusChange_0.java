/*
**************************************************************************************
* Program Name  : AssetStatusChange.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Entity class for Asset Status Change module.
*                 This class maps to asset_status_change table and stores
*                 asset lifecycle status changes such as Repair, Replace, Scrap.
*
* Fields        : statusChangeId (PK),
*                 statusChangeCode,
*                 changeDate,
*                 assetId,
*                 assetName,
*                 currentStatus,
*                 newStatus,
*                 changeReason,
*                 initiatedBy,
*                 approvedBy,
*                 assetType,
*                 assetMake,
*                 assetModel,
*                 serialNumber,
*                 location,
*                 assignedTo,
*                 repairVendor,
*                 expectedReturnDate,
*                 replacementReference,
*                 scrapReference,
*                 disposalDate,
*                 remarks,
*                 createdDate,
*                 status,
*                 loginId
*
* Called From   : AssetStatusChangeServiceImpl, AssetStatusChangeRepository
* Beans Accessed: AssetStatusChange (Entity), asset_status_change (Table)
**************************************************************************************
*/
package com.coder.asset_status_change.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name = "asset_status_change")
public class AssetStatusChange {

    /* ================= PRIMARY ================= */
    @Id
    private String assetStatusChangeId;
    private String assetStatusChangeCode;

    /* ================= DATES ================= */
    private LocalDate assetStatusCreatedDate;
    private LocalDate assetStatusChangeDate;

    /* ================= ASSET ================= */
    private String assetId;
    private String assetName;
    private String assetType;
    private String assetSerialNumber;

    /* ================= STATUS ================= */
    private String assetCurrentStatus;
    private String assetNewStatus;

    /* ================= REASON ================= */
    private String assetStatusChangeReason;
    private String assetStatusChangeRemarks;

    /* ================= USERS ================= */
    private String assetChangeInitiatedBy;
    private String assetChangeApprovedBy;
    private String assetStatusChangeAssignedTo;

    /* ================= APPROVAL ================= */
    private String approvalStatus; // Pending / Approved / Rejected
    private LocalDate approvalDate;

    /* ================= REPAIR ================= */
    private String assetRepairVendor;
    private LocalDate assetExpectedReturnDate;
    private Double repairCost;

    /* ================= REPLACEMENT ================= */
    private String replacementAssetId;
    private LocalDate replacementDate;

    /* ================= SCRAP ================= */
    private String scrapReason;
    private LocalDate scrapDate;

    /* ================= REFERENCES ================= */
    private String callId;
    private String allocationId;
    private String returnId;
    private String replacementId;

    /* ================= AUDIT ================= */
    private String createdBy;
    private LocalDate createdDate;
    private String updatedBy;
    private LocalDate updatedDate;

    /* ================= SYSTEM ================= */
    private String assetStatus; // Active / Inactive

    /* ================= LOGIN ================= */
    private String loginId;
}