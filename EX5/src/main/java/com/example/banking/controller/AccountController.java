package com.example.banking.controller;

import com.example.banking.dto.AccountRegistrationRequest;
import com.example.banking.dto.AccountRegistrationResponse;
import com.example.banking.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller cung cấp các API liên quan đến tài khoản.
 */
@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    /**
     * API đăng ký mở tài khoản cơ bản.
     * @param request Thông tin đăng ký từ client
     * @return Thông tin tài khoản đã tạo và mã HTTP 201
     */
    @PostMapping("/register")
    public ResponseEntity<AccountRegistrationResponse> register(@Valid @RequestBody AccountRegistrationRequest request) {
        // Gọi service xử lý logic nghiệp vụ
        AccountRegistrationResponse response = accountService.registerAccount(request);
        // Trả về kết quả với mã thành công 201 Created
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
