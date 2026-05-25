package tn.enis;

import java.util.Date;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

import lombok.AllArgsConstructor;
import tn.enis.DAO.PublicationRepository;
import tn.enis.Entity.Publication;

@SpringBootApplication
@AllArgsConstructor
@EnableDiscoveryClient
@EnableFeignClients
public class PublicationService1Application{


    private final PublicationRepository publicationRepository;

    public static void main(String[] args) {
        SpringApplication.run(PublicationService1Application.class, args);
    }

   
}
