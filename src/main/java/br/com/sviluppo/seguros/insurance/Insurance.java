package br.com.sviluppo.seguros.insurance;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "insurances")
@Getter
@Setter
public class Insurance {

    private UUID number;
    private String clientCPF;
    private InsuranceCategory category;
    private BigDecimal value;

}
