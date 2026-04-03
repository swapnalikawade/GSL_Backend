/*
**************************************************************************************
* Program Name  : SpareEntry.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To store and manage Spare Entry details such as Issue/Return
*                 of spares against calls/assets including stock and cost info.
*
* Fields        : spareEntryId (PK),
*                 spareEntryCode,
*                 entryDate,
*                 entryType (Issue | Return | etc),
*                 callId,
*                 assetId,
*                 clientName,
*                 engineerName,
*                 department,
*                 spareEntryStatus (Open | Closed | Pending | Active | Inactive),
*                 status (Active | Inactive),
*                 spareCategory,
*                 spareName,
*                 compatibleAssetType,
*                 quantityUsed,
*                 unit,
*                 serialNumber,
*                 warrantyApplicable (Yes | No),
*                 remarks,
*                 unitCost,
*                 totalCost,
*                 stockAvailable,
*                 stockAfterEntry,
*                 loginId
*
* Notes         : This entity maps to table spare_entry and is used for
*                 inventory tracking and spare consumption management.
*
* Called From   : SpareEntryController, SpareEntryServiceImpl
* Beans Accessed: spare_entry (Table)
**************************************************************************************
*/
package com.coder.spare.entry.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "spare_entry")
public class SpareEntry {

    @Id
    @Column(name = "spare_entry_id")
    private String spareEntryId;

    private String spareEntryCode;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate spareEntryDate;

    private String spareEntryType;
    private String spareEntrycallId;

    private String spareEntryassetId;
    private String spareEntryclientName;
    private String spareEntryengineerName;
    private String department;

    private String spareEntryCategory;
    private String spareEntryName;

    private Integer spareEntryquantityUsed;
    private String spareEntryunit;

    private String spareEntryserialNumber;
    private String spareEntrywarrantyApplicable;

    private String spareEntryremarks;

    private Double spareEntryunitCost;
    private Double spareEntrytotalCost;
    @Column(name = "spare_entry_compatible_asset_type")
    private String spareEntryCompatibleAssetType;

    private Integer spareEntrystockAvailable;
    private Integer spareEntrystockAfterEntry;

    private String spareEntryStatus;
    @Column(name = "login_id")
    private String loginId;
    
    /* ===== Audit Fields ===== */

    private LocalDate createdDate;
    private LocalDate updatedDate;
}
