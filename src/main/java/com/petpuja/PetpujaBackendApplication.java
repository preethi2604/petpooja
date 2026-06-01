package com.petpuja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PetpujaBackendApplication {

    public static void main(String[] args) {

    	SpringApplication.run(
    			PetpujaBackendApplication.class,
                args
        );
    }
}




