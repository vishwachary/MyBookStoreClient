package org.example.mybookstoreclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name="mybookstore" , url = "http://localhost:8080")
public interface MyBookStoreClient {

    @GetMapping("/api/v1/books")
    List<BookDto> getBooks(@RequestHeader("Authorization") String bearerToken);

    @PostMapping("/auth/token")
    JwtResponse getAuthToken(@RequestParam String email , @RequestParam String role);
}
