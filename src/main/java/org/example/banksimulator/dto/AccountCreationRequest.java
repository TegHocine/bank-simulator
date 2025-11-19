package org.example.banksimulator.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountCreationRequest {
    @Schema(description = "ID of the customer for whom the account is being created", example = "1")
    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    @Schema(description = "Initial deposit amount for the account", example = "1000.00")
    @NotNull(message = "initialDeposit cannot be null")
    @Positive
    private BigDecimal initialDeposit;
}
