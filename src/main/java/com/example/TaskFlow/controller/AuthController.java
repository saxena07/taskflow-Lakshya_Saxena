package com.example.TaskFlow.controller;

import com.example.TaskFlow.Constants;
import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.request.UserLoginRequest;
import com.example.TaskFlow.model.response.ProjectResponse;
import com.example.TaskFlow.model.response.ServiceResponse;
import com.example.TaskFlow.model.response.UserAuthResponse;
import com.example.TaskFlow.model.response.UserLoginResponse;
import com.example.TaskFlow.service.IAuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService userService;

    @PostMapping("/register")
    public ResponseEntity<ServiceResponse<UserAuthResponse>> register(@Valid @RequestBody final UserAuthRequest userAuthRequest) {
        UserAuthResponse userAuthResponse = userService.registerUser(userAuthRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ServiceResponse<>(userAuthResponse, Constants.USER_REGISTERED));
    }

    @PostMapping("/login")
    public ServiceResponse<UserLoginResponse> register(@Valid @RequestBody final UserLoginRequest userLoginRequest) {
        UserLoginResponse userLoginResponse = userService.loginUser(userLoginRequest);
        return new ServiceResponse<>(userLoginResponse, Constants.USER_LOGGED_IN);
    }
}
