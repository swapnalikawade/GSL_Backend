/*
**************************************************************************************
* Program Name  : AssetAllocationApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application class for Asset Allocation module.
*                 This class is used to bootstrap and launch the Asset Allocation service.
*
* Called From   : Application Startup
* Beans Accessed: AssetAllocationApplication (Spring Boot Main Class)
**************************************************************************************
*/
package com.coder.asset.allocation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AssetAllocationApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetAllocationApplication.class, args);
	}

}
