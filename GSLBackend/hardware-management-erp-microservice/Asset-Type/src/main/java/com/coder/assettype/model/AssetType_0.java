/*
**************************************************************************************
* Program Name  : AssetType.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To store Asset Type master details like type name, category, SLA, AMC applicability.
* Called From   : AssetTypeController
* Beans Accessed: NA (Entity Class)
**************************************************************************************
*/
package com.coder.assettype.model;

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
@Table(name = "assetType_info")
public class AssetType {

    @Id
    private String assetTypeId;
    private String assetTypeCode;
    private String assetTypeName;
    private String assetCategory;
    private String assetTypeWarranty;
    private String assetTypeWarrantyStartDate;
    private String assetTypeWarrantyEndDate;
    private String assetTypeWarrantyDuration;
    private String assetTypeSerialNumber;   // 🔥 fixed
    private LocalDate assetTypeCreatedDate;    // 🔥 fixed
    private LocalDate assetTypeUpdatedDate;    // 🔥 fixed
    private String assetTypeCreatedBy;    // 🔥 fixed
    private String assetstatus;
    /* Angular mapping fields */
    private String loginId;                 // 🔥 fixed
   
   

}
