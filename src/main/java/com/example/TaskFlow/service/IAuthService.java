package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.response.UserAuthResponse;

public interface IAuthService {

    public UserAuthResponse registerUser(final UserAuthRequest userRequest);
}
