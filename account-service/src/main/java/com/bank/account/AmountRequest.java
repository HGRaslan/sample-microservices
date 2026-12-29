package com.bank.account;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class AmountRequest {

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotBlank
    private String reference;
}
