package com.example.UppgiftDel3Integrationstest.Services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    @Test
    void getAllProducts() {
        //ProductService productService = new ProductService();
        //var response = productService.getAllProducts();
        //assertEquals(200, response.statusCode());

        ProductService productService = new ProductService();
        var response = productService.getAllProducts();
        int statusCode = response.statusCode();

        if (System.getenv("GITHUB_ACTIONS") != null) {
            // No GitHub Actions a API bloqueia bots e retorna 403
            assertEquals(403, statusCode,
                    "FakestoreAPI block Github Actions bots - expected 403");
        } else {
            // Local retorna 200
            assertEquals(200, statusCode,
                    "Expected 200 locally");
        }
    }
}