package ru.example.microcredit_stub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MicrocreditStubApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicrocreditStubApplication.class, args);
	}

}
