package com.example.QuoteVault.service;
import com.example.QuoteVault.dto.QuotePostRequest;
import com.example.QuoteVault.dto.QuotePostResponse;
import com.example.QuoteVault.entity.QuotePost;
import com.example.QuoteVault.exception.BadRequestException;
import com.example.QuoteVault.exception.ResourceNotFoundException;
import com.example.QuoteVault.repository.QuotePostRepository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuotePostService {

    private final QuotePostRepository quotePostRepository;
    private final FileStorageService fileStorageService;
    private final ImageModerationService imageModerationService;
    private final UserService userService;
    public QuotePostService(QuotePostRepository quotePostRepository,
                            FileStorageService fileStorageService,
                            ImageModerationService imageModerationService,
                            UserService userService) {
        this.quotePostRepository = quotePostRepository;
        this.fileStorageService = fileStorageService;
        this.imageModerationService = imageModerationService;
        this.userService = userService;
    }

    public QuotePostResponse createPost(QuotePostRequest request, MultipartFile image) throws BadRequestException {

        QuotePostResponse response = new QuotePostResponse();
        boolean textEmpty = request.getQuoteText() == null || request.getQuoteText().isBlank();
        boolean imageEmpty = image == null || image.isEmpty();

        if(textEmpty && imageEmpty) {
            throw new BadRequestException("Not a valid Quote");
        }
        String imageUrl = null;
        if (image != null && !image.isEmpty()) {
            imageUrl = fileStorageService.storeFile(image);
        }

        QuotePost post = new QuotePost();
        post.setQuoteText(request.getQuoteText());
        post.setQuoteAuthor(request.getQuoteAuthor());
        post.setImageUrl(imageUrl);
        post.setCreatedAt(LocalDateTime.now());
        post.setCreatedBy(userService.getCurrentUser());
        QuotePost saved =  quotePostRepository.save(post);

        response.setId(saved.getId());
        response.setQuoteText(saved.getQuoteText());
        response.setQuoteAuthor(saved.getQuoteAuthor());
        response.setImageUrl(saved.getImageUrl());
        response.setCreatedAt(saved.getCreatedAt());
        response.setCreatedByUsername(saved.getCreatedBy().getUsername());
        response.setCreatedByEmail(saved.getCreatedBy().getEmail());
        response.setCreatedById(saved.getCreatedBy().getId());
        return response;
    }

    @Cacheable(value = "posts", key = "#id")
    public QuotePostResponse getPostById(Long id) {
        System.out.println("Fetching post from MySQL...");
        QuotePost post =  quotePostRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        return convertQuotePosttoQuotePostResponse(post) ;
    }

    @Cacheable(value = "posts", key = "'all'")
    public List<QuotePostResponse> getAllPosts() {
        List<QuotePost> quotes = new ArrayList<>();
        System.out.println("Fetching all posts from MySQL...");
        quotes =  quotePostRepository.findAll();
        List<QuotePostResponse> result = new ArrayList<>();

        for(QuotePost q :quotes){
            result.add(convertQuotePosttoQuotePostResponse(q));
        }

        return result;
    }


    public void deletePost(Long id) {
        QuotePost post = quotePostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        quotePostRepository.delete(post);
    }

    private QuotePostResponse convertQuotePosttoQuotePostResponse(QuotePost q) {
        QuotePostResponse response = new QuotePostResponse();
        response.setId(q.getId());
        response.setQuoteText(q.getQuoteText());
        response.setQuoteAuthor(q.getQuoteAuthor());
        response.setImageUrl(q.getImageUrl());
        response.setCreatedAt(q.getCreatedAt());
        response.setCreatedByUsername(q.getCreatedBy().getUsername());
        response.setCreatedByEmail(q.getCreatedBy().getEmail());
        response.setCreatedById(q.getCreatedBy().getId());

        return response;
    }
}