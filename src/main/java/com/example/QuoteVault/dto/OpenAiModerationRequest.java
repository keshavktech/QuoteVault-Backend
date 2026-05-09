package com.example.QuoteVault.dto;
import java.util.List;
import java.util.Map;

public record OpenAiModerationRequest(
        String model,
        List<Map<String, Object>> input
) {}
