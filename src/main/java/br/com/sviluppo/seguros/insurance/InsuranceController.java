package br.com.sviluppo.seguros.insurance;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RequestMapping("/api/v1/insurance")
@RestController
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService service;


    @GetMapping("/simulate")
    public ResponseEntity<SimulationResponse> simulate(@RequestParam("cpf") String cpf, @RequestParam("category") InsuranceCategory category) {
        return ResponseEntity.ok(service.simulate(cpf, category));
    }

    @PostMapping("/buy")
    public ResponseEntity<BuyInsuranceResponse> buy(@RequestBody BuyInsuranceRequest request) {
        BuyInsuranceResponse response = service.buy(request);
        URI uri = UriComponentsBuilder.fromUriString("/api/v1/insurance/{number}").buildAndExpand(response.insurance().getNumber()).toUri();
        return ResponseEntity.created(uri).build();
    }


}
