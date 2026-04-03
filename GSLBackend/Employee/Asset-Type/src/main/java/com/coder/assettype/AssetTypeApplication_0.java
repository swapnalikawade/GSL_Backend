/*
**************************************************************************************
* Program Name  : AssetTypeApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application class for Asset Type module.
*                 Used to bootstrap and start the Asset Type microservice.
*
* Fields        : None
*
* Functions     : main(String[] args)
*
* Called From   : Server startup / Spring Boot launcher
* Calls To      : SpringApplication.run()
**************************************************************************************
*/

package com.coder.assettype;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AssetTypeApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssetTypeApplication.class, args);
    }

}
