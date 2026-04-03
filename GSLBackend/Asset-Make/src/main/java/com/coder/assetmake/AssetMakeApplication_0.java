/*
**************************************************************************************
* Program Name  : AssetMakeApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application class for Asset Make module.
*                 This class is responsible for bootstrapping and starting
*                 the Asset Make microservice in the GSWBS system.
*
* Fields        : N/A
*
* Functions     : main()
*
* URL Base Path : /assetMake_service
*
* Called From   : Application startup (Tomcat / Embedded Server)
* Calls To      : SpringApplication.run()
* Beans Accessed: AssetMakeController, AssetMakeServiceImpl, AssetMakeRepository,
*                 AssetMake (Entity)
**************************************************************************************
*/
package com.coder.assetmake;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AssetMakeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetMakeApplication.class, args);
	}

}
