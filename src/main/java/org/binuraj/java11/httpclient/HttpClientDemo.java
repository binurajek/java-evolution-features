package org.binuraj.java11.httpclient;

import java.net.URI;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/**
 * Java 11 - HTTP Client API (JEP 321, standardized from incubator)
 * Supports HTTP/1.1, HTTP/2, WebSocket, sync and async requests.
 */
public class HttpClientDemo {

    public static void main(String[] args) throws Exception {

        // 1. Build a shared HttpClient
        HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

        // 2. Synchronous GET request
        HttpRequest getRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/get"))
            .header("Accept", "application/json")
            .timeout(Duration.ofSeconds(10))
            .GET()
            .build();

        HttpResponse<String> response = client.send(getRequest, BodyHandlers.ofString());
        System.out.println("Status: " + response.statusCode());
        System.out.println("HTTP version: " + response.version());
        System.out.println("Body (first 200 chars): " + response.body().substring(0, Math.min(200, response.body().length())));

        // 3. Asynchronous GET request
        CompletableFuture<HttpResponse<String>> asyncResponse = client.sendAsync(
            HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/uuid"))
                .build(),
            BodyHandlers.ofString()
        );
        asyncResponse.thenApply(HttpResponse::body)
                     .thenAccept(body -> System.out.println("Async response: " + body))
                     .join();

        // 4. POST request with JSON body
        String json = "{\"name\": \"Java 11\", \"version\": 11}";
        HttpRequest postRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/post"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpResponse<String> postResponse = client.send(postRequest, BodyHandlers.ofString());
        System.out.println("POST status: " + postResponse.statusCode());

        // 5. Response headers
        response.headers().map().forEach((k, v) -> System.out.println("Header: " + k + " = " + v));
    }
}
