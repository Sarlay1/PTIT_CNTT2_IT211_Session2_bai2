package com.example.session2_bai2.service.impl;

import com.example.session2_bai2.model.dto.request.CustomerRequest;

import com.example.session2_bai2.model.dto.response.CustomerResponse;

import com.example.session2_bai2.model.entity.Customer;

import com.example.session2_bai2.repository.CustomerRepository;

import com.example.session2_bai2.service.CustomerService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CustomerServiceImpl
        implements CustomerService {

    private final CustomerRepository
            customerRepository;

    @Override
    public CustomerResponse create(
            CustomerRequest request
    ) {

        Customer customer =
                Customer.builder()
                        .name(request.getName())
                        .email(request.getEmail())
                        .build();

        customer =
                customerRepository.save(customer);

        return mapToResponse(customer);
    }

    @Override
    public CustomerResponse update(
            Long id,
            CustomerRequest request
    ) {

        Customer customer =
                customerRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Customer not found"
                                )
                        );

        customer.setName(request.getName());

        customer.setEmail(request.getEmail());

        customer =
                customerRepository.save(customer);

        return mapToResponse(customer);
    }

    @Override
    public CustomerResponse getById(
            Long id
    ) {

        Customer customer =
                customerRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Customer not found"
                                )
                        );

        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAll() {

        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private CustomerResponse mapToResponse(
            Customer customer
    ) {

        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .build();
    }
}