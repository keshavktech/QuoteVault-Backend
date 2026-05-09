package com.example.QuoteVault.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class QuotePostResponse {

    private Long id;
    private String quoteText;
    private String quoteAuthor;
    private String imageUrl;
    private LocalDateTime createdAt;
    private String createdByUsername;
    private String createdByEmail;
    private Long createdById;
}
