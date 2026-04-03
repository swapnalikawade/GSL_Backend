/*
**************************************************************************************
* Program Name  : SpareEntryApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 16, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : Entry point for Spare Entry Spring Boot Application.
*                 This class is responsible for bootstrapping and starting
*                 the Spare Entry microservice.
*
* Notes         : This application exposes REST APIs for Spare Entry module
*                 and connects to database using Spring Data JPA.
*
* Called From   : Application startup (Java main method)
* Beans Accessed: SpringApplication (Spring Boot)
**************************************************************************************
*/
package com.coder.spare.entry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SpareEntryApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpareEntryApplication.class, args);
	}

}
