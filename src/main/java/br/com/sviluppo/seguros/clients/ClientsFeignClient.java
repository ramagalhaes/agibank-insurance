package br.com.sviluppo.seguros.clients;

import br.com.sviluppo.seguros.domain.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "clients", url = "http://localhost:8080/api/v1/clients")
public interface ClientsFeignClient {

    @GetMapping("/{cpf}")
    ResponseEntity<Client> getClientByCpf(@PathVariable String cpf);
}
