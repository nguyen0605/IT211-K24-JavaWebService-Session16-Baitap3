# BT3 - Tùy chỉnh UserDetails với UserPrincipal

## Nội dung đã hoàn thiện
- Tạo `User` entity lưu thông tin đăng nhập.
- Tạo `UserRepository` với hàm `findByUsername`.
- Tạo `UserPrincipal` implement `UserDetails`.

## Cấu trúc chính
- `entity/User.java`
- `repository/UserRepository.java`
- `security/UserPrincipal.java`

## Điểm kỹ thuật quan trọng
- `UserPrincipal` giữ nguyên object `User` để dễ mở rộng lấy thêm thông tin sau này.
- `getAuthorities()` trả về danh sách quyền đã được truyền vào constructor.
- `isEnabled()` đọc trực tiếp từ `user.isEnabled()`.

## Ghi chú
Project này tập trung vào tầng entity, repository và lớp cầu nối bảo mật nên chưa triển khai luồng đăng nhập hoàn chỉnh.
