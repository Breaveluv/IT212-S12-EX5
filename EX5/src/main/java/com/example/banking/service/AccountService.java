package com.example.banking.service;

import com.example.banking.dto.AccountRegistrationRequest;
import com.example.banking.dto.AccountRegistrationResponse;

/**
 * Interface định nghĩa các nghiệp vụ liên quan đến tài khoản.
 */
public interface AccountService {
    /**
     * Thực hiện đăng ký mở tài khoản mới.
     * @param request Thông tin đăng ký
     * @return Kết quả đăng ký
     */
    AccountRegistrationResponse registerAccount(AccountRegistrationRequest request);
}
