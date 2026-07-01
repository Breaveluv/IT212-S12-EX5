# BÁO CÁO CẢI TIẾN HỆ THỐNG (REFACTOR REPORT)

## 1. Phân tích Code cũ (Trước Refactor)
*   **Code Smell**: Logic validation nằm trực tiếp trong Service (`accountRepository.existsByCitizenId`).
*   **Technical Debt**: Sử dụng `RuntimeException` chung chung, không có cấu trúc lỗi rõ ràng cho Client.
*   **Vi phạm SOLID**:
    *   **Single Responsibility Principle (SRP)**: `AccountServiceImpl` vừa thực hiện logic nghiệp vụ, vừa thực hiện validation.
*   **Thiếu Logging**: Khó khăn trong việc truy vết lỗi khi hệ thống gặp sự cố trên Production.

## 2. Các cải tiến đã thực hiện (Sau Refactor)
| Tiêu chí | Trước Refactor | Sau Refactor |
| :--- | :--- | :--- |
| **Xử lý ngoại lệ** | Dùng `RuntimeException` rải rác, trả về lỗi mặc định của Spring. | Áp dụng **Global Exception Handler** (`@RestControllerAdvice`) với cấu trúc `ErrorResponse` chuẩn. |
| **Validation** | Code cứng trong Service. | Tách ra lớp **AccountValidator** riêng biệt (Tuân thủ SRP). |
| **Logging** | Không có log. | Bổ sung **SLF4J Logging** tại các điểm quan trọng (Bắt đầu, Lưu thành công, Lỗi). |
| **Cấu trúc lỗi** | Trả về WhiteLabel Error Page hoặc JSON không nhất quán. | Trả về JSON nhất quán với đầy đủ thông tin: timestamp, status, error, message, path, validationErrors. |
| **Tính an toàn** | Không dùng @Transactional. | Thêm `@Transactional` để đảm bảo tính toàn vẹn dữ liệu. |

## 3. Danh sách các file thay đổi/thêm mới
1.  `dto/ErrorResponse.java`: DTO chuẩn hóa cấu trúc lỗi trả về.
2.  `exception/BusinessException.java`: Exception tùy chỉnh cho lỗi nghiệp vụ.
3.  `exception/GlobalExceptionHandler.java`: Lớp tập trung xử lý mọi ngoại lệ.
4.  `service/validation/AccountValidator.java`: Tách logic kiểm tra dữ liệu.
5.  `service/impl/AccountServiceImpl.java`: Refactor lại service, thêm logging và validator.
