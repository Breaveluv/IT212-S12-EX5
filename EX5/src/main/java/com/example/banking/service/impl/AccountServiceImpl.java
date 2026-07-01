package com.example.banking.service.impl;

import com.example.banking.dto.AccountRegistrationRequest;
import com.example.banking.dto.AccountRegistrationResponse;
import com.example.banking.entity.Account;
import com.example.banking.repository.AccountRepository;
import com.example.banking.service.AccountService;
import com.example.banking.service.validation.AccountValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lớp triển khai các nghiệp vụ của AccountService.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountValidator accountValidator;

    @Override
    @Transactional
    public AccountRegistrationResponse registerAccount(AccountRegistrationRequest request) {
        log.info("Bắt đầu đăng ký tài khoản cho: {}", request.getFullName());

        // 1. Tách lớp Validation: Đưa logic kiểm tra ra khỏi Service chính
        accountValidator.validateRegistration(request);

        // 2. Sinh số tài khoản ngẫu nhiên (Giả lập logic nghiệp vụ)
        String accountNumber = "VIB" + System.currentTimeMillis() % 100000000;

        // 3. Tạo đối tượng Entity để lưu vào DB
        Account account = Account.builder()
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .accountNumber(accountNumber)
                .status("PENDING") // Trạng thái mặc định khi mới đăng ký
                .build();

        // 4. Lưu vào cơ sở dữ liệu
        Account savedAccount = accountRepository.save(account);
        log.info("Đã lưu tài khoản mới thành công: {}", savedAccount.getAccountNumber());

        // 5. Chuyển đổi sang DTO để trả về cho Controller
        return AccountRegistrationResponse.builder()
                .accountId(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus())
                .build();
    }
}
