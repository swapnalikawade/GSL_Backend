/*
**************************************************************************************
* Program Name  : EmployeeApplication.java
* Author        : Kawade Swapnali
* Date          : Feb 12, 2026
* System Name   : gswbs
* SRF No.       : 
* Purpose       : Main Spring Boot application class for Employee module.
*                 Responsible for bootstrapping the Employee microservice.
*
* Called From   : Application Startup
* Beans Accessed: -
**************************************************************************************
*/

package com.coder.Employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EmployeeApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApplication.class, args);
	}

}
