/*
**************************************************************************************
* Program Name  : AssetReplacement.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To define Asset Replacement entity model for storing replacement
*                 details of faulty or damaged assets.
*
* Fields        : replacementId (PK),
*                 replacementCode,
*                 replacementDate,
*                 replacementType,
*                 callId,
*                 initiatedBy,
*                 department,
*                 status,
*                 oldAssetId,
*                 oldAssetName,
*                 oldAssetType,
*                 oldSerialNumber,
*                 oldAmcStatus,
*                 faultDescription,
*                 assetCondition,
*                 newAssetName,
*                 newAssetType,
*                 makeModel,
*                 newSerialNumber,
*                 newAmcWarrantyStatus,
*                 issuedBy,
*                 issueDate,
*                 approvalRemarks,
*                 approvedBy,
*                 approvalDate,
*                 loginId
*
* Mapped Table  : asset_replacement_info
*
* Called From   : AssetReplacementRepository, AssetReplacementServiceImpl
* Beans Accessed: AssetReplacement (Entity)
**************************************************************************************
*/
package com.coder.asset_replacement.model;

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
@Table(name = "asset_replacement_info")
public class AssetReplacement {

    /* ================= PRIMARY KEY ================= */
    @Id
  
    private String assetReplacementId;

    private String assetReplacementCode;

    private LocalDate assetReplacementDate;

    private String assetReplacementType;

    private String assetReplacementCallId;

    private String assetReplacementInitiatedBy;

    private String department;


    /* ================= OLD ASSET DETAILS ================= */
    private String oldAssetId;

  
    private String oldAssetName;

    private String oldAssetType;

    private String oldAssetSerialNumber;

    private String oldAmcStatus;  // AMC | Warranty | Out of AMC

    private String assetCondition;
    
    private String assetFaultDescription;
    
    /* NEW ASSET */
    private String newAssetId;
    
    private String newAssetName;
    
    private String newAssetSerialNumber;
    

    /* ================= SYSTEM ================= */
    private String status;
    
    private String loginId;
}
