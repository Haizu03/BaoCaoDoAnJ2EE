package com.ume.petsalon.service;

import com.ume.petsalon.entity.Product;
import com.ume.petsalon.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private FileStorageService fileStorageService;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(1L)
                .name("Thức ăn cho mèo")
                .slug("thuc-an-cho-meo")
                .price(new BigDecimal("150000"))
                .stockQuantity(100)
                .isActive(true)
                .isFeatured(true)
                .viewCount(0)
                .build();
    }

    @Test
    void findAll_shouldReturnPageOfProducts() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Product> page = new PageImpl<>(List.of(product));
        when(productRepository.findByIsActiveTrue(pageable)).thenReturn(page);

        Page<Product> result = productService.findAll(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Thức ăn cho mèo", result.getContent().get(0).getName());
        verify(productRepository).findByIsActiveTrue(pageable);
    }

    @Test
    void findById_shouldReturnProduct() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Optional<Product> result = productService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Thức ăn cho mèo", result.get().getName());
    }

    @Test
    void findById_shouldReturnEmptyWhenNotFound() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Product> result = productService.findById(999L);

        assertFalse(result.isPresent());
    }

    @Test
    void findBySlug_shouldReturnProduct() {
        when(productRepository.findBySlug("thuc-an-cho-meo")).thenReturn(Optional.of(product));

        Optional<Product> result = productService.findBySlug("thuc-an-cho-meo");

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void findFeatured_shouldReturnFeaturedProducts() {
        when(productRepository.findByIsFeaturedTrueAndIsActiveTrue()).thenReturn(List.of(product));

        List<Product> result = productService.findFeatured();

        assertEquals(1, result.size());
        assertTrue(result.get(0).isFeatured());
    }

    @Test
    void save_withoutImage_shouldSaveProduct() {
        when(productRepository.save(any(Product.class))).thenReturn(product);

        Product result = productService.save(product);

        assertNotNull(result);
        assertEquals("Thức ăn cho mèo", result.getName());
        verify(productRepository).save(product);
    }

    @Test
    void save_withNullSlug_shouldGenerateSlug() {
        Product newProduct = Product.builder()
                .name("Sữa tắm cho chó")
                .price(new BigDecimal("200000"))
                .build();
        when(productRepository.save(any(Product.class))).thenReturn(newProduct);

        productService.save(newProduct, null);

        assertNotNull(newProduct.getSlug());
        verify(productRepository).save(newProduct);
    }

    @Test
    void deleteById_shouldCallRepository() {
        productService.deleteById(1L);

        verify(productRepository).deleteById(1L);
    }

    @Test
    void incrementViewCount_shouldIncrementAndSave() {
        productService.incrementViewCount(product);

        assertEquals(1, product.getViewCount());
        verify(productRepository).save(product);
    }

    @Test
    void search_shouldDelegateToRepository() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Product> page = new PageImpl<>(List.of(product));
        when(productRepository.searchProducts(eq(1L), eq(null), eq("mèo"), eq(pageable))).thenReturn(page);

        Page<Product> result = productService.search(1L, null, "mèo", pageable);

        assertEquals(1, result.getTotalElements());
    }
}
