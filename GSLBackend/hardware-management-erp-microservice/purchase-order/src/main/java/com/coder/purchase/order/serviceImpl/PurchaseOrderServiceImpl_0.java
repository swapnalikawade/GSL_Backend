/*
**************************************************************************************
* Program Name  : PurchaseOrderServiceImpl.java
* Author        : Kawade Swapnali
* Date          : Feb 14, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : To implement business logic for Purchase Order module such as
*                 Fetch, Save (bulk with auto PurchaseOrder ID generation),
*                 Update and Delete (single & bulk) with duplicate validation.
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
* Functions     : getSinglePurchaseOrder(),
*                 getAllPurchaseOrderByLoginId(),
*                 saveAllPurchaseOrder(),
*                 update(),
*                 delete(),
*                 multipalDelete()
*
* Called From   : PurchaseOrderController
* Beans Accessed: PurchaseOrderRepository, PurchaseOrder (Entity)
**************************************************************************************
*/
package com.coder.purchase.order.serviceImpl;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.coder.purchase.order.model.PurchaseOrder;
import com.coder.purchase.order.model.SaveToPurchaseOrderResponse;
import com.coder.purchase.order.repository.PurchaseOrderRepository;
import com.coder.purchase.order.service.PurchaseOrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private final PurchaseOrderRepository purchaseOrderRepository;

    /* FETCH SINGLE PurchaseOrder BY PurchaseOrder ID */
    @Override
    public PurchaseOrder getSinglePurchaseOrder(String purchaseOrderId) {
        Optional<PurchaseOrder> purchaseOrderOp =
                purchaseOrderRepository.findById(purchaseOrderId);

        if (purchaseOrderOp.isEmpty()) {
            throw new NoSuchElementException("Purchase Order record does not exist!");
        }
        return purchaseOrderOp.get();
    }
    
    /* FETCH ALL PURCHASE ORDER */
    @Override
    public List<PurchaseOrder> fetchAllPurchaseOrder(){
    	return purchaseOrderRepository.findAll();
    }

    /*
     * FETCH ALL PURCHASEORDER BY LOGIN ID
     */
    @Override
    public List<PurchaseOrder> getAllPurchaseOrderByLoginId(String loginId) {
        return purchaseOrderRepository.findAllByLoginId(loginId);
    }

    /*
     * SAVE MULTIPLE PurchaseOrders AT ONE TIME AND AUTO-GENERATE ID
     * Example: PO/2026/001
     */
    @Override
    public SaveToPurchaseOrderResponse saveAllPurchaseOrder(List<PurchaseOrder> purchaseOrders) {

        String prefix = "PO";
        int currentYear = Year.now().getValue();
        String idPrefix = prefix + "/" + currentYear + "/";

        List<PurchaseOrder> saveToPurchaseOrder = new ArrayList<>();
        List<String> duplicateMessages = new ArrayList<>();

        List<String> existingIds =
                purchaseOrderRepository.findTopByPrefix(idPrefix, PageRequest.of(0, 1));

        int nextNumber = 1;
        if (!existingIds.isEmpty()) {
            String latestId = existingIds.get(0);   // PO/2026/001
            String[] parts = latestId.split("/");

            if (parts.length == 3) {
                try {
                    nextNumber = Integer.parseInt(parts[2]) + 1;
                } catch (NumberFormatException e) {
                    nextNumber = 1;
                }
            }
        }

        for (PurchaseOrder d : purchaseOrders) {

            Optional<PurchaseOrder> exists =
                    purchaseOrderRepository.checkDuplicateRecords(
                            d.getPurchaseOrdervendorName(), d.getPurchaseOrdercreatedDate(), d.getLoginId());

            if (exists.isPresent()) {
                duplicateMessages.add(
                        "Purchase Order already exists for vendor: " + d.getPurchaseOrdervendorName());
                continue;
            }

            String formattedNumber = String.format("%03d", nextNumber++);
            d.setPurchaseOrderId(idPrefix + formattedNumber);
            saveToPurchaseOrder.add(d);
        }

        List<PurchaseOrder> saved = purchaseOrderRepository.saveAll(saveToPurchaseOrder);

        SaveToPurchaseOrderResponse response = new SaveToPurchaseOrderResponse();
        response.setSavedPurchaseOrders(saved); 
        response.setDuplicateMessages(duplicateMessages);
        return response;
    }

    /*
     * UPDATE SINGLE PurchaseOrder BY PurchaseOrder ID
     */
    @Override
    public PurchaseOrder update(String purchaseOrderId, PurchaseOrder purchaseOrder) {

        Optional<PurchaseOrder> purchaseOrderOp =
                purchaseOrderRepository.findById(purchaseOrderId);

        if (purchaseOrderOp.isEmpty()) {
            throw new NoSuchElementException("Purchase Order record does not exist!");
        }

        PurchaseOrder db = purchaseOrderOp.get();

        /* ========= PO BASIC INFO ========= */

        db.setPurchaseOrderNo(purchaseOrder.getPurchaseOrderNo());
        db.setPurchaseOrderexpectedDeliveryDate(purchaseOrder.getPurchaseOrderexpectedDeliveryDate());

        db.setPurchaseOrdervendorName(purchaseOrder.getPurchaseOrdervendorName());
        db.setPurchaseOrdervendorContactNo(purchaseOrder.getPurchaseOrdervendorContactNo());
        db.setPurchaseOrdervendorGSTNo(purchaseOrder.getPurchaseOrdervendorGSTNo());

        db.setPurchaseOrdershippingAddress(purchaseOrder.getPurchaseOrdershippingAddress());


        /* ========= ASSET DETAILS ========= */

        db.setPurchaseOrderassetType(purchaseOrder.getPurchaseOrderassetType());
        db.setPurchaseOrderassetMake(purchaseOrder.getPurchaseOrderassetMake());
        db.setPurchaseOrderassetModel(purchaseOrder.getPurchaseOrderassetModel());

        db.setPurchaseOrderquantity(purchaseOrder.getPurchaseOrderquantity());


        /* ========= PRICING ========= */

        db.setPurchaseOrderunitPrice(purchaseOrder.getPurchaseOrderunitPrice());
        db.setPurchaseOrderdiscount(purchaseOrder.getPurchaseOrderdiscount());

        db.setPurchaseOrdersubTotal(purchaseOrder.getPurchaseOrdersubTotal());
        db.setPurchaseOrdertaxAmount(purchaseOrder.getPurchaseOrdertaxAmount());
        db.setPurchaseOrdergstPercentage(purchaseOrder.getPurchaseOrdergstPercentage());

        db.setPurchaseOrdertotalDiscount(purchaseOrder.getPurchaseOrdertotalDiscount());
        db.setPurchaseOrdertotalTax(purchaseOrder.getPurchaseOrdertotalTax());

        db.setPurchaseOrdershippingCharges(purchaseOrder.getPurchaseOrdershippingCharges());

        db.setPurchaseOrdergrandTotal(purchaseOrder.getPurchaseOrdergrandTotal());

        db.setPurchaseOrderadvancePaid(purchaseOrder.getPurchaseOrderadvancePaid());

        db.setPurchaseOrderbalanceAmount(purchaseOrder.getPurchaseOrderbalanceAmount());


        /* ========= APPROVAL ========= */

        db.setPurchaseOrderapprovedBy(purchaseOrder.getPurchaseOrderapprovedBy());
        db.setPurchaseOrderapprovedDate(purchaseOrder.getPurchaseOrderapprovedDate());

        db.setPurchaseOrderremarks(purchaseOrder.getPurchaseOrderremarks());


        /* ========= PAYMENT ========= */

        db.setPurchaseOrderpaymentStatus(purchaseOrder.getPurchaseOrderpaymentStatus());
        db.setPurchaseOrderpaymentMode(purchaseOrder.getPurchaseOrderpaymentMode());

        db.setPurchaseOrdertransactionReference(purchaseOrder.getPurchaseOrdertransactionReference());


        /* ========= META ========= */

        db.setPurchaseOrderstatus(purchaseOrder.getPurchaseOrderstatus());

        db.setPurchaseOrderupdatedDate(LocalDate.now());
        db.setLoginId(purchaseOrder.getLoginId());

        return purchaseOrderRepository.saveAndFlush(db);
    }

    /* DELETE MULTIPLE PurchaseOrders AT ONE TIME BY PurchaseOrder ID LIST */
    @Override
    public boolean multipalDelete(List<String> purchaseOrderIds) {
        purchaseOrderRepository.deleteAllById(purchaseOrderIds);
        return true;
    }
}
