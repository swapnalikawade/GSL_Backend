/*
**************************************************************************************
* Program Name  : AssetReplacementApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot Application class for Asset Replacement module.
*                 This class is responsible for:
*                 - Bootstrapping the Asset Replacement microservice
*                 - Initializing Spring context and configurations
*                 - Starting embedded server for REST APIs
**************************************************************************************
*/
package com.coder.asset_replacement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AssetReplacementApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetReplacementApplication.class, args);
	}

}
