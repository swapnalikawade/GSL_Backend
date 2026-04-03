/*
**************************************************************************************
* Program Name  : AssetBoughtApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 10, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application class for Asset Bought (Misc Purchase)
*                 module. This class is the entry point of the Asset Bought service.
*
* Description   : Boots the Asset Bought microservice and initializes all Spring
*                 components such as Controllers, Services, Repositories and Entities.
*
* Called From   : Spring Boot runtime
* Beans Accessed: All beans under com.coder.asset_bought package
**************************************************************************************
*/
package com.coder.asset_bought;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AssetBoughtApplication {

	public static void main(String[] args) {
		SpringApplication.run(AssetBoughtApplication.class, args);
	}

}
