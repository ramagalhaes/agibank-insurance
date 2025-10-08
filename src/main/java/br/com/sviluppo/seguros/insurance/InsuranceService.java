package br.com.sviluppo.seguros.insurance;

import br.com.sviluppo.seguros.clients.ClientsFeignClient;
import br.com.sviluppo.seguros.domain.Client;
import br.com.sviluppo.seguros.exceptions.ClientNotFoundException;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository repository;
    private final ClientsFeignClient feignClient;
    private static final BigDecimal BASE_PRICE = new BigDecimal("1000");

    public SimulationResponse simulate(String cpf, InsuranceCategory category) {
        try {
            feignClient.getClientByCpf(cpf);
            return new SimulationResponse(cpf, category, category.priceFor(BASE_PRICE));
        } catch (FeignException.FeignClientException e) {
            if (e.status() == 404) {
                throw new ClientNotFoundException("Client not found");
            }
            // EXECUTAR FALLBACK
            throw e;
        }
    }

    public BuyInsuranceResponse buy(BuyInsuranceRequest req) {
        try {
            feignClient.getClientByCpf(req.cpf());
            Insurance insurance = repository.save(new Insurance(UUID.randomUUID(), req.cpf(), req.category(), req.category().priceFor(BASE_PRICE)));
            return new BuyInsuranceResponse(insurance);
        } catch (FeignException.FeignClientException e) {
            if (e.status() == 404) {
                throw new ClientNotFoundException("Client not found");
            }
            // EXECUTAR FALLBACK
            throw e;
        }
    }

}
