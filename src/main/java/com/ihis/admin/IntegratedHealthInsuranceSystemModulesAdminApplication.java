package com.ihis.admin;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IntegratedHealthInsuranceSystemModulesAdminApplication {

	public static void main(String[] args) {
		SpringApplication.run(IntegratedHealthInsuranceSystemModulesAdminApplication.class, args);
	
		
		
	}
	@Bean
	public ModelMapper modelMapper() {
		ModelMapper mo=new ModelMapper();
		mo.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		return mo;
	}

}
