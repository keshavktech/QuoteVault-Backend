package com.example.QuoteVault.repository;
import com.example.QuoteVault.entity.QuotePost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuotePostRepository extends JpaRepository<QuotePost, Long> {
}
