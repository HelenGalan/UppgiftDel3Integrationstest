package com.example.UppgiftDel3Integrationstest.Services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    @Test
    void getAllProducts() {
        ProductService productService = new ProductService();
        var response = productService.getAllProducts();
        assertEquals(200, response.statusCode());
    }
}