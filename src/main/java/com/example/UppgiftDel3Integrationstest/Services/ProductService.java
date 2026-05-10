package com.example.UppgiftDel3Integrationstest.Services;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ProductService {
    public HttpResponse<String> getAllProducts () {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://fakestoreapi.com/products"))
                    .GET()
                    .build();

            var response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .join();

            return response;
      }
}
