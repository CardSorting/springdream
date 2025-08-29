package com.springdream.ecommerce.repository;

import com.springdream.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIdAndIsActiveTrue(Long categoryId);
    Page<Product> findByCategoryIdAndIsActiveTrue(Long categoryId, Pageable pageable);

    List<Product> findByIsMockupTrueAndIsActiveTrue();
    Page<Product> findByIsMockupTrueAndIsActiveTrue(Pageable pageable);

    List<Product> findByIsMockupFalseAndIsActiveTrue();
    Page<Product> findByIsMockupFalseAndIsActiveTrue(Pageable pageable);

    Optional<Product> findBySlug(String slug);

    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.isMockup = :isMockup AND p.isActive = true")
    List<Product> findByCategoryAndMockupStatus(@Param("categoryId") Long categoryId, @Param("isMockup") Boolean isMockup);

    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.isMockup = :isMockup AND p.isActive = true")
    Page<Product> findByCategoryAndMockupStatus(@Param("categoryId") Long categoryId, @Param("isMockup") Boolean isMockup, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.title LIKE %:title% AND p.isActive = true")
    List<Product> findByTitleContainingIgnoreCase(@Param("title") String title);

    @Query("SELECT p FROM Product p WHERE p.title LIKE %:title% AND p.isActive = true")
    Page<Product> findByTitleContainingIgnoreCase(@Param("title") String title, Pageable pageable);

    boolean existsBySlug(String slug);
}