package com.example.banking.repository;

import com.example.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository để thao tác với bảng accounts trong cơ sở dữ liệu.
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    // Tìm kiếm tài khoản theo số CCCD để kiểm tra trùng lặp
    boolean existsByCitizenId(String citizenId);
}
