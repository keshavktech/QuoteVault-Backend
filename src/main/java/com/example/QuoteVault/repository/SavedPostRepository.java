package com.example.QuoteVault.repository;
import com.example.QuoteVault.entity.QuotePost;
import com.example.QuoteVault.entity.SavedPost;
import com.example.QuoteVault.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SavedPostRepository
        extends JpaRepository<SavedPost, Long> {

    boolean existsByUserAndPost(User user, QuotePost post);

    Optional<SavedPost> findByUserAndPost(User user, QuotePost post);

    List<SavedPost> findByUser(User user);
}
