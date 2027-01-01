package com.ilyas.banque_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MontantRequest(@NotNull @Positive BigDecimal montant) {
}
