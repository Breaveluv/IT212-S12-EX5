package com.example.banking.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entity đại diện cho thông tin tài khoản ngân hàng trong cơ sở dữ liệu.
 */
@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String phone;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true, length = 12)
    private String citizenId;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private String status; // PENDING, ACTIVE
}
