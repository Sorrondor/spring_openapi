package com.app.openapi.api;

import com.app.openapi.domain.dto.trip.Items;
import com.app.openapi.service.OpenApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.net.URISyntaxException;

@RestController
@RequestMapping("/trip/*")
@RequiredArgsConstructor
public class OpenAPI {

    private final OpenApiService openApiService;

    @GetMapping("state")
    public Items state() throws URISyntaxException, IOException {
        return openApiService.getTripResponse();
    }
}
