/*
**************************************************************************************
* Program Name  : PurchaseOrder.java
* Author        : Kawade Swapnali
* Date          : Feb 14, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To store and manage Purchase Order details including
*                 vendor info, asset details, quantity, pricing and tax.
*
* Fields        : purchaseOrderId (PK),
*                 purchaseOrderNo,
*                 vendorName,
*                 vendorGSTNo,
*                 vendorAddress,
*                 requestedBy,
*                 purchaseOrderStatus,
*                 assetType,
*                 assetMake,
*                 assetModel,
*                 description,
*                 quantity,
*                 unitPrice,
*                 gstPercentage,
*                 gstAmount,
*                 subTotal,
*                 grandTotal,
*                 purchaseOrderCreateDate,
*                 deliveryLocation,
*                 expectedDate,
*                 loginId,
*                 status
*
* Notes         : This entity maps to table purchaseOrder_info and is used
*                 for procurement and purchase order management.
*
* Called From   : PurchaseOrderController, PurchaseOrderServiceImpl
* Beans Accessed: purchaseOrder_info (Table)
**************************************************************************************
*/
package com.coder.purchase.order.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "purchase_order_info")
public class PurchaseOrder {

    /* ========= PRIMARY KEY ========= */

    @Id
    private String purchaseOrderId;   // PO/2026/001


    /* ========= PO BASIC INFO ========= */

    private String purchaseOrderNo;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate purchaseOrderexpectedDeliveryDate;

    private String  purchaseOrdervendorName;
    private String  purchaseOrdervendorContactNo;
    private String  purchaseOrdervendorGSTNo;

    private String  purchaseOrdershippingAddress;


    /* ========= ASSET DETAILS ========= */

    private String  purchaseOrderassetType;
    private String  purchaseOrderassetMake;
    private String  purchaseOrderassetModel;

    private Integer  purchaseOrderquantity;


    /* ========= PRICING ========= */

    private BigDecimal  purchaseOrderunitPrice;

    private BigDecimal  purchaseOrderdiscount;

    private BigDecimal  purchaseOrdersubTotal;
    private BigDecimal  purchaseOrdertaxAmount;
    private BigDecimal  purchaseOrdergstPercentage;

    private BigDecimal  purchaseOrdertotalDiscount;
    private BigDecimal  purchaseOrdertotalTax;

    private BigDecimal  purchaseOrdershippingCharges;

    private BigDecimal  purchaseOrdergrandTotal;

    private BigDecimal  purchaseOrderadvancePaid;

    private BigDecimal  purchaseOrderbalanceAmount;
    
    /* ========= APPROVAL ========= */

    private String  purchaseOrderapprovedBy;
    private LocalDate  purchaseOrderapprovedDate;

    private String  purchaseOrderremarks;
    /* ========= PAYMENT ========= */

    private String  purchaseOrderpaymentStatus;      // Paid / Pending / Partial
    private String  purchaseOrderpaymentMode;        // Cash / UPI / NEFT

    private String  purchaseOrdertransactionReference;


    /* ========= META ========= */

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate  purchaseOrdercreatedDate;
    @JsonFormat(pattern = "yyyy-MM-dd")

    private LocalDate  purchaseOrderupdatedDate;

    private String  purchaseOrdercreatedBy;


    private String  purchaseOrderstatus;             // Active / Cancelled
    private String loginId;

    /* ========= AUTO DATE HANDLING ========= */

  
}