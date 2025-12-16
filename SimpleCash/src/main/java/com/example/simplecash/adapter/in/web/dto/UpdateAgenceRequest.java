package com.example.simplecash.adapter.in.web.dto;

import java.time.LocalDate;

public record UpdateAgenceRequest(
        LocalDate dateCreation,
        Long managerId) {
}
