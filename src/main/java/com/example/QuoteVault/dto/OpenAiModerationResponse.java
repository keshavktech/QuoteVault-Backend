package com.example.QuoteVault.dto;

import java.util.List;

public record OpenAiModerationResponse(
        List<Result> results
) {
    public record Result(
            boolean flagged
    ) {}
}