package com.example.TaskFlow.model.response;

import lombok.Data;

@Data
public class ServiceResponse<T> {

    private T data;
    private String message;

    public ServiceResponse(T data) {
        this.data = data;
    }

    public ServiceResponse(T data, String message) {
        this.data = data;
        this.message = message;
    }


}
