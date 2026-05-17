package com.example.session2_bai2.controller;

import com.example.session2_bai2.model.dto.request.CustomerRequest;

import com.example.session2_bai2.response.ApiDataResponse;

import com.example.session2_bai2.service.CustomerService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/customers")

@RequiredArgsConstructor

public class CustomerController {

    private final CustomerService
            customerService;

    @PostMapping
    public ApiDataResponse<?> create(

            @RequestBody
            CustomerRequest request
    ) {

        return ApiDataResponse.builder()

                .status(201)

                .message("Create success")

                .data(
                        customerService.create(request)
                )

                .build();
    }

    @PutMapping("/{id}")
    public ApiDataResponse<?> update(

            @PathVariable Long id,

            @RequestBody
            CustomerRequest request
    ) {

        return ApiDataResponse.builder()

                .status(200)

                .message("Update success")

                .data(
                        customerService.update(
                                id,
                                request
                        )
                )

                .build();
    }

    @GetMapping("/{id}")
    public ApiDataResponse<?> getById(
            @PathVariable Long id
    ) {

        return ApiDataResponse.builder()

                .status(200)

                .message("Success")

                .data(
                        customerService.getById(id)
                )

                .build();
    }

    @GetMapping
    public ApiDataResponse<?> getAll() {

        return ApiDataResponse.builder()

                .status(200)

                .message("Success")

                .data(
                        customerService.getAll()
                )

                .build();
    }
}