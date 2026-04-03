
/*
**************************************************************************************
* Program Name  : AssetStatusChangeApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 17, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application class for Asset Status Change module.
*
* Description   : This class is the entry point of the Asset Status Change microservice.
*                 It is responsible for bootstrapping and starting the Spring Boot
*                 application context for Asset Status Change related REST APIs.
*
* Called From   : Application startup (Main method)
* Calls To      : SpringApplication.run()
* Beans Used    : All Spring-managed components in asset_status_change module
**************************************************************************************
*/
package com.coder.asset_status_change;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AssetStatusChangeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetStatusChangeApplication.class, args);
	}

}
