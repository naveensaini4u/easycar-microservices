package com.naveen.easycar_inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EasycarInventoryApplication {

	public static void main(String[] args) {
		SpringApplication.run(EasycarInventoryApplication.class, args);
	}

}
