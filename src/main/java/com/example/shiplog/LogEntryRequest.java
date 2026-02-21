package com.example.shiplog;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LogEntryRequest(
        @NotBlank String message,
        @NotNull LogLevel level
) {}
