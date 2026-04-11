package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.request.UserLoginRequest;
import com.example.TaskFlow.model.response.UserAuthResponse;
import com.example.TaskFlow.model.response.UserLoginResponse;
import jakarta.validation.Valid;

public interface IAuthService {

    public UserAuthResponse registerUser(final UserAuthRequest userRequest);

    public UserLoginResponse loginUser(final UserLoginRequest userLoginRequest);
}
