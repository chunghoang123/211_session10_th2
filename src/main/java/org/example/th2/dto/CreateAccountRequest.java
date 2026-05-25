package org.example.th2.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotNull
    private Long userId;

    @NotNull
    @Positive
    private Double balance;
}