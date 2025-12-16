package com.example.simplecash.adapter.in.web.dto;

import java.time.LocalDate;

public record CreateAgenceRequest(
        String id,
        LocalDate dateCreation,
        Long managerId) {
}
