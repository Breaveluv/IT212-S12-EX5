# System Architecture Diagram

Sơ đồ luồng xử lý chức năng "Đăng ký mở tài khoản cơ bản":

```mermaid
sequenceDiagram
    participant Client as User/Client
    participant Controller as AccountController
    participant Service as AccountService (Impl)
    participant Repo as AccountRepository
    participant DB as Database (H2/PostgreSQL)

    Client->>Controller: POST /api/v1/accounts/register (fullName, phone, email, citizenId)
    Note over Controller: @Valid (Validation dữ liệu đầu vào: Email, 12 số CCCD,...)
    
    Controller->>Service: registerAccount(RequestDTO)
    
    Service->>Repo: existsByCitizenId(citizenId)
    Repo->>DB: Query check tồn tại
    DB-->>Repo: Result
    Repo-->>Service: boolean
    
    alt Nếu CitizenId đã tồn tại
        Service-->>Controller: Throw RuntimeException
        Controller-->>Client: 400 Bad Request / 500 Error
    else Nếu CitizenId chưa tồn tại
        Service->>Service: Sinh accountNumber & set status PENDING
        Service->>Repo: save(AccountEntity)
        Repo->>DB: INSERT INTO accounts
        DB-->>Repo: Saved Data (ID)
        Repo-->>Service: AccountEntity
        Service-->>Controller: AccountRegistrationResponse (DTO)
        Controller-->>Client: 201 Created (accountId, accountNumber, status)
    end
```

## Các lớp chính trong hệ thống:
1.  **AccountController**: Tiếp nhận request, validation dữ liệu thô.
2.  **AccountRegistrationRequest**: DTO định nghĩa cấu trúc dữ liệu gửi lên.
3.  **AccountService**: Chứa logic nghiệp vụ (kiểm tra trùng lặp, sinh số tài khoản).
4.  **AccountRepository**: Interface giao tiếp với database qua Spring Data JPA.
5.  **Account**: Entity ánh xạ trực tiếp xuống bảng dữ liệu.
