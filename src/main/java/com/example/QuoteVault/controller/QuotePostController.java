package com.example.QuoteVault.controller;

import com.example.QuoteVault.dto.QuotePostRequest;
import com.example.QuoteVault.dto.QuotePostResponse;
import com.example.QuoteVault.entity.QuotePost;
import com.example.QuoteVault.service.QuotePostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/posts")
public class QuotePostController {

    private final QuotePostService quotePostService;

    public QuotePostController(QuotePostService quotePostService) {
        this.quotePostService = quotePostService;
    }

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public QuotePostResponse createPost(
            @Valid @ModelAttribute QuotePostRequest request,
            @RequestPart(value = "image" , required = false) MultipartFile image
    ) {
        return quotePostService.createPost(request, image);
    }

    @GetMapping("/{id}")
    public QuotePostResponse getPostById(@PathVariable Long id) {
        return quotePostService.getPostById(id);
    }

    @GetMapping
    public List<QuotePostResponse> getAllPosts() {
        return quotePostService.getAllPosts();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePost(@PathVariable Long id) {
        quotePostService.deletePost(id);
    }
}