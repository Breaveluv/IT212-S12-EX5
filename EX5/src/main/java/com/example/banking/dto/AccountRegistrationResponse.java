package com.example.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) phản hồi kết quả đăng ký tài khoản cho client.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRegistrationResponse {
    private Long accountId;
    private String accountNumber;
    private String status;
}
