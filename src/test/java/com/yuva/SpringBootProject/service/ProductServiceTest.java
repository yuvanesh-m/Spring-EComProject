package com.yuva.SpringBootProject.service;

import com.yuva.SpringBootProject.model.Product;
import com.yuva.SpringBootProject.repo.ProductRepo;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProductServiceTest {

    @Mock
    private ProductRepo repo;

    @InjectMocks
    private ProductService service;

    private Product product;
    private MockMultipartFile file;

    @BeforeAll
    static void beforeAll() {
        System.out.println("========== STARTING PRODUCT SERVICE TESTS ==========");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("========== ALL TESTS COMPLETED ==========");
    }

    @BeforeEach
    void setUp() {

        product = new Product();

        product.setId(1);
        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setBrand("Dell");
        product.setCategory("Electronics");
        product.setPrice(new BigDecimal("75000"));
        product.setProductAvailable(true);
        product.setStockQuantity(10);
        product.setReleaseDate(new Date());

        file = new MockMultipartFile(
                "imageFile",
                "laptop.png",
                "image/png",
                "Dummy Image".getBytes()
        );

        System.out.println("Before Each Test");
    }

    @AfterEach
    void tearDown() {
        System.out.println("After Each Test");
    }

    @Test
    @Order(1)
    void testGetAllProducts() {

        List<Product> products = Arrays.asList(product);

        Mockito.when(repo.findAll()).thenReturn(products);

        List<Product> result = service.getAllProducts();

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Laptop", result.get(0).getName());

        Mockito.verify(repo).findAll();
    }

    @Test
    @Order(2)
    void testGetProduct() {

        Mockito.when(repo.findById(1))
                .thenReturn(Optional.of(product));

        Product result = service.getProduct(1);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.getId());
        Assertions.assertEquals("Laptop", result.getName());

        Mockito.verify(repo).findById(1);
    }

    @Test
    @Order(3)
    void testGetProductNotFound() {

        Mockito.when(repo.findById(1))
                .thenReturn(Optional.empty());

        Product result = service.getProduct(1);

        Assertions.assertNotNull(result);

        Mockito.verify(repo).findById(1);
    }

    @Test
    @Order(4)
    void testAddProduct() throws IOException {

        Mockito.when(repo.save(Mockito.any(Product.class)))
                .thenReturn(product);

        Product saved = service.addProduct(product, file);

        Assertions.assertNotNull(saved);
        Assertions.assertEquals("Laptop", saved.getName());

        Mockito.verify(repo).save(product);
    }

    @Test
    @Order(5)
    void testUpdateProduct() throws IOException {

        Mockito.when(repo.save(Mockito.any(Product.class)))
                .thenReturn(product);

        Product updated = service.updateProduct(1, product, file);

        Assertions.assertNotNull(updated);
        Assertions.assertEquals("Laptop", updated.getName());

        Mockito.verify(repo).save(product);
    }

    @Test
    @Order(6)
    void testDeleteProduct() {

        Mockito.when(repo.findById(1))
                .thenReturn(Optional.of(product));

        boolean result = service.deleteProduct(1);

        Assertions.assertTrue(result);

        Mockito.verify(repo).findById(1);
        Mockito.verify(repo).deleteById(1);
    }

    @Test
    @Order(7)
    void testDeleteProductNotFound() {

        Mockito.when(repo.findById(1))
                .thenReturn(Optional.empty());

        boolean result = service.deleteProduct(1);

        Assertions.assertFalse(result);

        Mockito.verify(repo).findById(1);
        Mockito.verify(repo, Mockito.never()).deleteById(Mockito.anyInt());
    }

    @Test
    @Order(8)
    void testSearchProduct() {

        List<Product> products = Arrays.asList(product);

        Mockito.when(repo.searchProduct("Laptop"))
                .thenReturn(products);

        List<Product> result = service.searchProduct("Laptop");

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Laptop", result.get(0).getName());

        Mockito.verify(repo).searchProduct("Laptop");
    }

}