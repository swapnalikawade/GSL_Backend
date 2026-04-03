/*
**************************************************************************************
* Program Name  : AssetBought.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : To map Asset Bought (Misc Purchase) master data with database table.
*
* Description   : This entity represents assets purchased through miscellaneous
*                 procurement such as Laptop, Printer, UPS, AC, CCTV, etc.
*                 It stores classification, brand, warranty, purchase, and
*                 administrative details.
*
* Table Name    : asset_bought_info
*
* Fields        : miscPurchaseId          -> Primary Key (Auto-generated ID)
*                 miscPurchaseCode        -> Asset code / tag
*                 assetCategory           -> IT / Non-IT / Electrical / Mechanical
*                 assetType               -> Laptop / Printer / UPS / AC / CCTV
*                 itemName                -> Exact Asset name
*                 brandMake               -> Brand / Manufacturer
*                 model                   -> Model number / name
*                 department              -> Department owning asset
*                 stockLocation           -> Physical location of asset
*                 assetStatus             -> Working / Not Working / Under Repair
*                 warrantyApplicable      -> Yes / No
*                 warrantyPeriodMonths    -> Warranty in months
*                 purchaseDate            -> Purchase date
*                 vendorName              -> Vendor / AMC provider
*                 billInvoiceNo           -> Invoice number
*                 attachment              -> Invoice / Warranty file path or URL
*                 purchasedBy             -> User who purchased asset
*                 status                  -> Active / Inactive
*                 remarks                 -> Additional remarks
*                 createdDate             -> Record created date
*                 updatedDate             -> Record updated date
*                 loginId                 -> Company / Login identifier
*
* Called From   : AssetBoughtServiceImpl
* Beans Accessed: AssetBought (Entity), asset_bought_info (Table)
**************************************************************************************
*/
package com.coder.asset_bought.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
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
@Table(name = "asset_bought_info")
public class AssetBought {

    /* ================= PRIMARY KEY ================= */
    @Id
    private String assetBoughtMiscPurchaseId;   

    private String assetBoughtMiscPurchaseCode;   

    /* ================= ASSET CLASSIFICATION ================= */
    private String assetBoughtAssetCategory;      
    private String assetBoughtAssetType;          
    private String assetBoughtItemName;          
    /* ================= OWNERSHIP / LOCATION ================= */
    private String assetBoughtDepartment;

    /* ================= ASSET STATUS ================= */
    private String assetBoughtVendor;
    
    private String assetBoughtSerialNumber;
    
    private String assetBoughtAssetStatus;      

    /* ================= WARRANTY / AMC ================= */
    private LocalDate assetBoughtPurchaseDate;
    
    /* ================= ADMIN / SYSTEM ================= */
    
    private String assetBoughtPurchasedBy;

    private String assetBoughtRemarks;

    /* ================= SYSTEM AUDIT ================= */
    private LocalDate assetBoughtCreatedDate;

    private LocalDate assetBoughtUpdatedDate;
    
    
    /* ================= DOCUMENTS ================= */
    private String assetBoughtBillInvoiceNo;

    private String assetBoughtAttachment;             
    private String assetBoughtStatus;  
    @Column(name = "login_id")
    private String loginId;
}
