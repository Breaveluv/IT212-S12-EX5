package com.example.banking.service.validation;

import com.example.banking.dto.AccountRegistrationRequest;
import com.example.banking.exception.BusinessException;
import com.example.banking.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountValidator {

    private final AccountRepository accountRepository;

    public void validateRegistration(AccountRegistrationRequest request) {
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new BusinessException("Số CCCD đã được đăng ký tài khoản!");
        }
        // Có thể thêm các logic validate phức tạp khác ở đây
    }
}
