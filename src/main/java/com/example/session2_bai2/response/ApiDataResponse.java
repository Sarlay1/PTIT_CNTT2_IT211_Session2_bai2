package com.example.session2_bai2.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApiDataResponse<T> {

    private int status;

    private String message;

    private T data;
}