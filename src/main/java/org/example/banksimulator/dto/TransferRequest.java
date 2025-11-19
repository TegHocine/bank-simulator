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
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {
    @Schema(description = "ID of the account to transfer money from", example = "1")
    @NotNull(message = "From account ID cannot be null")
    private Long fromAccountId;

    @Schema(description = "ID of the account to transfer money to", example = "2")
    @NotNull(message = "To account ID cannot be null")
    private Long toAccountId;

    @Schema(description = "Amount to transfer", example = "500.00")
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be greater than zero")
    private BigDecimal amount;

    @Schema(description = "Optional description of the transfer", example = "Rent payment")
    private String description;
}
