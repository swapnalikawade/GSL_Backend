/*
**************************************************************************************
* Program Name  : PurchaseOrderApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 14, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : Entry point for Purchase Order Spring Boot Application.
*                 This class is responsible for bootstrapping and starting
*                 the Purchase Order microservice.
*
* Notes         : This application exposes REST APIs for Purchase Order module
*                 and connects to database using Spring Data JPA.
*
* Called From   : Application startup (Java main method)
* Beans Accessed: SpringApplication (Spring Boot)
**************************************************************************************
*/
package com.coder.purchase.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PurchaseOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(PurchaseOrderApplication.class, args);
	}

}
