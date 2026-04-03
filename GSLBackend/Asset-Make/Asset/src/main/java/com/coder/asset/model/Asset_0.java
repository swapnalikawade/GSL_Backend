package com.coder.asset.model;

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
@Table(name = "asset_info")
public class Asset {

    /* ========= ASSET CORE ========= */
    @Id
    private String assetId;              // AST/2026/001
    private String assetCode;            // ASSET-LAP-001
    private String assetType;            // Laptop / Desktop
    private String assetModel;           // Latitude 5420
    private String assetName;            // Dell Latitude 5420
    private String assetserialNumber;
    private String assetmacNumber;
    private String assetipAddress;

    /* ========= WARRANTY ========= */

    private String assetwarrantyApplicable;   // Yes / No
    private LocalDate assetwarrantyStartDate;
    private LocalDate assetwarrantyEndDate;

    /* ========= AMC ========= */

    private String assetamcApplicable;        // Yes / No
    private LocalDate assetamcStartDate;
    private LocalDate assetamcEndDate;
  
    /* ========= STATUS ========= */

    private String assetStatus;               // Active / Inactive
    private String assetworkingStatus;        // Working / Repair / Scrap

    /* ========= META ========= */

    private LocalDate assetCreatedDate;
    private LocalDate assetUpdatedDate;
    private String assetCreatedBy;       // Admin / User
    private String loginId;              // company / user login id

}