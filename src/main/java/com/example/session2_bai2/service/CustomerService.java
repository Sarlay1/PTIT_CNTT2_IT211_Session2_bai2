package com.example.session2_bai2.service;

import com.example.session2_bai2.model.dto.request.CustomerRequest;

import com.example.session2_bai2.model.dto.response.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse create(
            CustomerRequest request
    );

    CustomerResponse update(
            Long id,
            CustomerRequest request
    );

    CustomerResponse getById(
            Long id
    );

    List<CustomerResponse> getAll();
}