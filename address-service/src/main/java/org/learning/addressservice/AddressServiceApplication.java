package org.learning.addressservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//below dependencies are not required as all these are inside addressservice package
// and its default package, so spring boot by default will scan all these
//@ComponentScan({"org.learning.addressservice.controller", "org.learning.addressservice.service"})
//@EntityScan("org.learning.addressservice.entity")
//@EnableJpaRepositories("org.learning.addressservice.repository")
public class AddressServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AddressServiceApplication.class, args);
	}

}
