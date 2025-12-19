package com.kss.learn.springbootunittesting.service;

import com.kss.learn.springbootunittesting.entity.Product;
import com.kss.learn.springbootunittesting.repository.ProductRepo;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    //@Mock
    @InjectMocks
    ProductService productService;

    @Mock
    ProductRepo productRepo;

    private static Product product = new Product();

    @BeforeAll // Class Level Setup - The method annotated by @BeforeAll will be executed once before all test cases
    public static void init(){
        System.out.println("Before All");

        product.setId(1);
        product.setName("Sample Product");
        product.setAuthor("Kur Waseem");
        product.setPrice(30);
    }

    @BeforeEach // Setup for Each Test - The method annotated by @BeforeEach will be executed before each test cases
    public void initEach(){
        System.out.println("Before Each");
    }

    @Test
    public void addProductShouldAddProductSuccessfully(){
        System.out.println("My First Unit Test");

//        Product product = new Product();
//        product.setId(1);
//        product.setName("Sample Product");
//        product.setAuthor("Kur Waseem");
//        product.setPrice(30);

        //Mockito.when(productRepo.save(product)).thenReturn(product);
        when(productRepo.save(product)).thenReturn(product);
        Product addedProduct = productService.addProduct(product);

        // Test if product matched to product
        //assertEquals(product.getId(), addedProduct.getId());
        //Assertions.assertEquals(2, addedProduct.getId());
        //Assertions.assertNotNull(addedProduct);
        //Assertions.assertTrue(product.getId() == 1);

        assertEquals(product.getId(), addedProduct.getId());
        assertNotNull(addedProduct);
        assertTrue(product.getId() == 1);
    }

    @Test
    public void addProductShouldThrowExceptionForInvalidProductName(){
        System.out.println("My First Unit Test");

//        Product product = new Product();
//        product.setId(1);
//        product.setName("");
//        product.setAuthor("Kur Waseem");
//        product.setPrice(30);

        product.setName("");

        RuntimeException runtimeException = assertThrows(RuntimeException.class, () -> {
            productService.addProduct(product);
        });

        assertEquals("Product Name is Invalid", runtimeException.getMessage());
        //verify(productRepo, times(0)).save(product);
        verify(productRepo, never()).save(any(Product.class));

    }

    @Test
    public void deleteProductByIdShouldDeleteProductSuccessfully(){
        System.out.println("Test Delete By Id");
        doNothing().when(productRepo).deleteById(1);
        productService.deleteProductById(1);
        verify(productRepo, times(1)).deleteById(1);
    }

    @Test
    public void testPrivateMethod_validateProductName() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        System.out.println("Test Private Method");
        Method validateProductName = ProductService.class.getDeclaredMethod("validateProductName", String.class);
        validateProductName.setAccessible(true);
        Boolean sampleProduct = (Boolean) validateProductName.invoke(productService, "Sample Product");
        assertTrue(sampleProduct);
    }

    @Test
    public void testPrivateMethod_validateProductNameIfIsInvalid() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        System.out.println("Test Private Method");
        Method validateProductName = ProductService.class.getDeclaredMethod("validateProductName", String.class);
        validateProductName.setAccessible(true);
        Boolean sampleProduct = (Boolean) validateProductName.invoke(productService, "");
        assertFalse(sampleProduct);
    }

    @AfterEach // Cleanup for Each Level - The method annotated by @AfterEach will be executed after each test cases
    public void cleanup(){
        System.out.println("After Each");
    }

    @AfterAll // Class Level Cleanup - The method annotated by @AfterAll will be executed once after all test cases
    public static void destroy(){
        System.out.println("After All");
    }

}