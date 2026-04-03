/*
**************************************************************************************
* Program Name  : AssetMake.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To define Asset Make (Brand) entity for Asset Management System.
*                 This entity stores brand-related details such as Make Name,
*                 Category, Supported Asset Types, and Support Information.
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
* Functions     : Getters/Setters (Lombok @Data),
*                 Constructors (NoArgsConstructor, AllArgsConstructor)
*
* Called From   : AssetMakeRepository,
*                 AssetMakeServiceImpl,
*                 AssetMakeController
*
* Beans Accessed: assetmake_info (Table)
**************************************************************************************
*/
package com.coder.assetmake.model;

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
@Table(name = "assetmake_info")
public class AssetMake {

    @Id
    private String assetMakeId;          // MAKE/2026/001
    private String assetMakeassetMakeCode;        // DEL, HP
    private String assetMakeName;        // Dell, HP
    private String assetMakeassetType;
    private String assetMakeCountryOfOrigin;      // USA, China
    private String assetMakeVendorName;      // USA, China
    private String assetMakeSupportEmail; 
    private String assetMakePhoneNumber;  
    private String assetMakeSupportWebsite; 
    private String assetMakeReplacementPolicy;     // 1800-xxx-xxxx
    private LocalDate assetMakeCreatedDate ;          // About brand
    private LocalDate assetMakeUpdatedDate; // yyyy-MM-dd
    private String loginId;              // Company/Login wise
    
   

}
