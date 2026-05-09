package com.example.QuoteVault.service;

import com.example.QuoteVault.entity.QuotePost;
import com.example.QuoteVault.entity.SavedPost;
import com.example.QuoteVault.entity.User;
import com.example.QuoteVault.exception.ResourceNotFoundException;
import com.example.QuoteVault.repository.QuotePostRepository;
import com.example.QuoteVault.repository.SavedPostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SavedPostService {

    private final SavedPostRepository savedPostRepository;
    private final QuotePostRepository quotePostRepository;
    private final UserService userService;

    public SavedPostService(
            SavedPostRepository savedPostRepository,
            QuotePostRepository quotePostRepository,
            UserService userService
    ) {
        this.savedPostRepository = savedPostRepository;
        this.quotePostRepository = quotePostRepository;
        this.userService = userService;
    }

    public void savePost(Long postId) {

        User currentUser = userService.getCurrentUser();

        QuotePost post = quotePostRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found"));

        boolean alreadySaved =
                savedPostRepository.existsByUserAndPost(
                        currentUser,
                        post
                );

        if (alreadySaved) {
            throw new RuntimeException("Post already saved");
        }

        SavedPost savedPost = new SavedPost();
        savedPost.setUser(currentUser);
        savedPost.setPost(post);
        savedPost.setSavedAt(LocalDateTime.now());

        savedPostRepository.save(savedPost);
    }

    public void unsavePost(Long postId) {

        User currentUser = userService.getCurrentUser();

        QuotePost post = quotePostRepository.findById(postId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Post not found"));

        SavedPost savedPost =
                savedPostRepository.findByUserAndPost(
                        currentUser,
                        post
                ).orElseThrow(() ->
                        new RuntimeException(
                                "Saved post not found"));

        savedPostRepository.delete(savedPost);
    }

    public List<SavedPost> getMySavedPosts() {
        User currentUser = userService.getCurrentUser();

        return savedPostRepository.findByUser(currentUser);
    }
}
