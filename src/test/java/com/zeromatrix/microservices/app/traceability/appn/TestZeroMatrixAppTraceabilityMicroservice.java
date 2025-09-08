package com.zeromatrix.microservices.api.gateway.appn;

import org.springframework.boot.SpringApplication;

public class TestZeroMatrixAppTraceabilityMicroservice {

	public static void main(String[] args) {
		SpringApplication.from(ZeroMatrixAppTraceabilityMicroserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
