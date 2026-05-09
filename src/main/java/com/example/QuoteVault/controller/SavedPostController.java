package com.example.QuoteVault.controller;
import com.example.QuoteVault.entity.SavedPost;
import com.example.QuoteVault.service.SavedPostService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/saved")
public class SavedPostController {

    private final SavedPostService savedPostService;

    public SavedPostController(
            SavedPostService savedPostService
    ) {
        this.savedPostService = savedPostService;
    }

    @PostMapping("/{postId}/save")
    @ResponseStatus(HttpStatus.CREATED)
    public void savePost(@PathVariable Long postId) {
        savedPostService.savePost(postId);
    }

    @DeleteMapping("/{postId}/save")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unsavePost(@PathVariable Long postId) {
        savedPostService.unsavePost(postId);
    }

    @GetMapping
    public List<SavedPost> getMySavedPosts() {
        return savedPostService.getMySavedPosts();
    }
}
