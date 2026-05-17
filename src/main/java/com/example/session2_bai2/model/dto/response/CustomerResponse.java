package com.example.session2_bai2.model.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class CustomerResponse {

    private Long id;

    private String name;

    private String email;
}