package com.example.QuoteVault.service;
import com.example.QuoteVault.dto.OpenAiModerationRequest;
import com.example.QuoteVault.dto.OpenAiModerationResponse;
import com.example.QuoteVault.exception.UnsafeImageException;
import org.springframework.web.client.RestClient;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Service
public class ImageModerationService {

    private final RestClient openAiRestClient;

    public ImageModerationService(RestClient openAiRestClient) {
        this.openAiRestClient = openAiRestClient;
    }

    public void validateImage(MultipartFile image) {
        String contentType = image.getContentType();

        if (contentType == null || !contentType.startsWith("image/")) {
            throw new UnsafeImageException("Only image files are allowed");
        }

        try {
            String base64Image = Base64.getEncoder().encodeToString(image.getBytes());
            String dataUrl = "data:" + contentType + ";base64," + base64Image;

            OpenAiModerationRequest request = new OpenAiModerationRequest(
                    "omni-moderation-latest",
                    List.of(
                            Map.of(
                                    "type", "image_url",
                                    "image_url", Map.of("url", dataUrl)
                            )
                    )
            );

            OpenAiModerationResponse response = openAiRestClient.post()
                    .body(request)
                    .retrieve()
                    .body(OpenAiModerationResponse.class);

            boolean flagged = response != null
                    && response.results() != null
                    && !response.results().isEmpty()
                    && response.results().get(0).flagged();

            if (flagged) {
                throw new UnsafeImageException("Uploaded image violates content policy");
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to process image for moderation", e);
        } catch (Exception e) {
            if (e instanceof UnsafeImageException) {
                throw e;
            }
            throw new RuntimeException("Image moderation check failed", e);
        }
    }
}