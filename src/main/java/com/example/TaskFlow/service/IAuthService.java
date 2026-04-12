package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.request.UserLoginRequest;
import com.example.TaskFlow.model.response.UserAuthResponse;
import com.example.TaskFlow.model.response.UserLoginResponse;
import jakarta.validation.Valid;

public interface IAuthService {

    public UserAuthResponse registerUser(@Valid final UserAuthRequest userRequest);

    public UserLoginResponse loginUser(@Valid final UserLoginRequest userLoginRequest);
}
