package br.com.sviluppo.seguros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableFeignClients(basePackages = "br.com.sviluppo.seguros.clients")
@EnableMongoRepositories(basePackages = {"br.com.sviluppo.seguros.insurance", "br.com.sviluppo.seguros.insurance" })
public class SegurosApplication {

    public static void main(String[] args) {
        SpringApplication.run(SegurosApplication.class, args);
    }

}
