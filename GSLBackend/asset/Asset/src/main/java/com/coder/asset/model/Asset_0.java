package com.coder.asset.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "asset_info")
public class Asset {

    /* ========= ASSET CORE ========= */

    @Id
    private String assetId;

    private String assetCode;
    private String assetType;
    private String assetModel;
    private String assetName;

    private String assetSerialNumber;
    private String assetMacNumber;
    private String assetIpAddress;

    /* ========= WARRANTY ========= */

    private String assetWarrantyApplicable;

    private LocalDate assetWarrantyStartDate;
    private LocalDate assetWarrantyEndDate;

    /* ========= AMC ========= */

    private String assetAmcApplicable;

    private LocalDate assetAmcStartDate;
    private LocalDate assetAmcEndDate;

    /* ========= STATUS ========= */

    private String assetStatus;
    private String assetWorkingStatus;

    /* ========= META ========= */

    private LocalDate assetCreatedDate;
    private LocalDate assetUpdatedDate;

    private String assetCreatedBy;
    private String loginId;
}