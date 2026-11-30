package org.company.settleflow;

import org.springframework.boot.SpringApplication;

public class TestSettleFlowApplication {

	public static void main(String[] args) {
		SpringApplication.from(SettleFlowApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
