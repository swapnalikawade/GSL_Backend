/*
**************************************************************************************
* Program Name  : AssetReturnApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 11, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot Application class for Asset Return module.
*                 This class is used to bootstrap and launch the Asset Return service.
*
* Fields        : N/A
*
* Functions     : main(String[] args)
*
* Called From   : Application startup (Spring Boot Runner / IDE / Command Line)
* Beans Accessed: AssetReturnController, AssetReturnServiceImpl,
*                 AssetReturnRepository, AssetReturn (Entity)
**************************************************************************************
*/

package com.coder.assetreturn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AssetReturnApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssetReturnApplication.class, args);
    }
}
