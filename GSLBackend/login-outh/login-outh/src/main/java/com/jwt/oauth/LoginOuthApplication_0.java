package com.jwt.oauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import com.jwt.oauth.config.RSAKeyRecord;

@EnableConfigurationProperties(RSAKeyRecord.class)
@SpringBootApplication
@EnableDiscoveryClient
public class LoginOuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoginOuthApplication.class, args);
	}

}
