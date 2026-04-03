/*
**************************************************************************************
* Program Name  : CallLoggingApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       :
* Purpose       : Main Spring Boot application starter for Call Logging module.
* Called From   : Application Startup (Spring Boot)
* Beans Accessed: NA
**************************************************************************************
*/
package com.coder.call_logging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CallLoggingApplication {

	public static void main(String[] args) {
		SpringApplication.run(CallLoggingApplication.class, args);
	}

}
