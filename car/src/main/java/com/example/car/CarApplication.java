package com.example.car;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class CarApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);
        restTemplate.setRequestFactory(requestFactory);

        return restTemplate;
    }

    @Bean
    org.springframework.boot.CommandLineRunner start(com.example.car.repositories.CarRepository carRepository) {
        return args -> {
            carRepository.save(new com.example.car.entities.Car(null, "Toyota", "Corolla", "A 25 333", 1L));
            carRepository.save(new com.example.car.entities.Car(null, "Renault", "Megane", "B 6 3456", 1L));
            carRepository.save(new com.example.car.entities.Car(null, "Peugeot", "301", "A 55 4444", 2L));
        };
    }

}
