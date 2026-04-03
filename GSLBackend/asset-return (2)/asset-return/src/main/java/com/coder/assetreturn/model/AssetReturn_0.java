/*
**************************************************************************************
* Program Name  : AssetReturn.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gsl
* SRF No.       :
* Purpose       : Entity class to represent Asset Return details.
*                 Used to store and manage returned asset information such as
*                 return date, asset details, condition on return, AMC status,
*                 and system record status.
*
*
**************************************************************************************
*/

package com.coder.assetreturn.model;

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
@Table(name = "asset_return-info")
public class AssetReturn {

    /* ================= PRIMARY KEY ================= */
    @Id
    private String assetreturnEntryId;   

    /* ================= RETURN DETAILS ================= */
    private LocalDate assetreturnDate;
    private String assetreturnType;     
    private String assetreturnStatus;    

    /* ================= ALLOCATION DETAILS ================= */
    private String allocationId;
    private LocalDate allocationDate;
    private String allocationLocation;

    /* ================= ASSET DETAILS ================= */
    private String assetId;
    private String assetName;
    private String assetType;
    private String assetMake;
    private String assetModel;
    private String serialNumber;

    /* ================= RETURNED BY DETAILS ================= */
    private String returnedBy;      
    private String department;

    /* ================= INSPECTION & AMC ================= */
    private String assetConditionOnReturn;  
    private String workingStatus;           
    private LocalDate inspectionDate;
    private String amcStatus;              
    private String storeLocation;

    /* ================= SYSTEM / RECORD STATUS ================= */
    private String recordStatus;   
    private String loginId;
    private LocalDate createdDate;
}
