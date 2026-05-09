package com.example.QuoteVault.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuotePostRequest {

    private String quoteText;
    @NotBlank(message = "Quote author cannot be blank")
    private String quoteAuthor;

}
