package com.example.demo.event;

import jakarta.validation.constraints.NotBlank;

public record Event(@NotBlank String type, @NotBlank String orderId) {
}