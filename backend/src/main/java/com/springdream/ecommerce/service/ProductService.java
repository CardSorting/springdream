package com.springdream.ecommerce.service;

import com.springdream.ecommerce.dto.ProductDTO;
import com.springdream.ecommerce.entity.Category;
import com.springdream.ecommerce.entity.Product;
import com.springdream.ecommerce.repository.CategoryRepository;
import com.springdream.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ProductDTO> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryIdAndIsActiveTrue(categoryId, pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndIsActiveTrue(categoryId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ProductDTO> getMockupProducts(Pageable pageable) {
        return productRepository.findByIsMockupTrueAndIsActiveTrue(pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> getMockupProducts() {
        return productRepository.findByIsMockupTrueAndIsActiveTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ProductDTO> getRegularProducts(Pageable pageable) {
        return productRepository.findByIsMockupFalseAndIsActiveTrue(pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> getRegularProducts() {
        return productRepository.findByIsMockupFalseAndIsActiveTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Page<ProductDTO> getProductsByCategoryAndType(Long categoryId, Boolean isMockup, Pageable pageable) {
        return productRepository.findByCategoryAndMockupStatus(categoryId, isMockup, pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> getProductsByCategoryAndType(Long categoryId, Boolean isMockup) {
        return productRepository.findByCategoryAndMockupStatus(categoryId, isMockup)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id)
                .map(this::convertToDTO);
    }

    public Optional<ProductDTO> getProductBySlug(String slug) {
        return productRepository.findBySlug(slug)
                .map(this::convertToDTO);
    }

    public Page<ProductDTO> searchProductsByTitle(String title, Pageable pageable) {
        return productRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(this::convertToDTO);
    }

    public List<ProductDTO> searchProductsByTitle(String title) {
        return productRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = convertToEntity(productDTO);
        
        if (productDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(productDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }
        
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setTitle(productDTO.getTitle());
        product.setShortDescriptor(productDTO.getShortDescriptor());
        product.setBrand(productDTO.getBrand());
        product.setDescription(productDTO.getDescription());
        product.setSlug(productDTO.getSlug());
        product.setPrice(productDTO.getPrice());
        product.setSku(productDTO.getSku());
        product.setStockQuantity(productDTO.getStockQuantity());
        product.setSizes(productDTO.getSizes());
        product.setColors(productDTO.getColors());
        product.setMaterials(productDTO.getMaterials());
        product.setImageUrl(productDTO.getImageUrl());
        product.setIsActive(productDTO.getIsActive());
        product.setIsMockup(productDTO.getIsMockup());

        if (productDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(productDTO.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        Product updatedProduct = productRepository.save(product);
        return convertToDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        product.setIsActive(false);
        productRepository.save(product);
    }

    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setShortDescriptor(product.getShortDescriptor());
        dto.setBrand(product.getBrand());
        dto.setDescription(product.getDescription());
        dto.setSlug(product.getSlug());
        dto.setCategoryId(product.getCategory() != null ? product.getCategory().getId() : null);
        dto.setCategoryName(product.getCategory() != null ? product.getCategory().getName() : null);
        dto.setPrice(product.getPrice());
        dto.setSku(product.getSku());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setSizes(product.getSizes());
        dto.setColors(product.getColors());
        dto.setMaterials(product.getMaterials());
        dto.setImageUrl(product.getImageUrl());
        dto.setIsActive(product.getIsActive());
        dto.setIsMockup(product.getIsMockup());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());
        return dto;
    }

    private Product convertToEntity(ProductDTO dto) {
        Product product = new Product();
        product.setTitle(dto.getTitle());
        product.setShortDescriptor(dto.getShortDescriptor());
        product.setBrand(dto.getBrand());
        product.setDescription(dto.getDescription());
        product.setSlug(dto.getSlug());
        product.setPrice(dto.getPrice());
        product.setSku(dto.getSku());
        product.setStockQuantity(dto.getStockQuantity());
        product.setSizes(dto.getSizes());
        product.setColors(dto.getColors());
        product.setMaterials(dto.getMaterials());
        product.setImageUrl(dto.getImageUrl());
        product.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
        product.setIsMockup(dto.getIsMockup() != null ? dto.getIsMockup() : false);
        return product;
    }
}