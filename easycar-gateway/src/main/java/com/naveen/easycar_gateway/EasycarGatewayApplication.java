package com.naveen.easycar_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EasycarGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(EasycarGatewayApplication.class, args);
	}

}
