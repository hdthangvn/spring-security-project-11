# Spring Security Project 11 - Learning Notes

## 📌 Tổng Quan Project

Đây là project học tập về **Spring Security** - framework bảo mật cho ứng dụng web Spring.
- **Phiên bản**: Spring Boot 4.0.6
- **Java**: 17
- **Port**: 8080
- **Kiểu xác thực**: Session-based (In-Memory)

---

## 🎯 Các Khái Niệm Quan Trọng

I **Authentication vs Authorization**

#### Authentication (Xác thực) - "Bạn là ai?"
- Kiểm chứng danh tính người dùng (username, password)
- Ví dụ: Đăng nhập với admin/123

#### Authorization (Phân quyền) - "Bạn được phép làm gì?"
- Kiểm tra quyền hạn của người dùng đã xác thực
- Ví dụ: Chỉ ADMIN mới vào được `/v1/admin/vip`

II **Roles & Authorities**

```java
// Roles (vai trò)
.roles("ADMIN", "USER")  // Tự động thêm "ROLE_" prefix
// Tương đương:
.authorities("ROLE_ADMIN", "ROLE_USER")

// Authorities (quyền hạn - chi tiết hơn)
.authorities("ROLE_USER", "ROLE_ADMIN", "ORDER_READ", "ORDER_WRITE")


III. Session-Based Authentication

1. User đăng nhập (POST /login)
   ↓
2. Spring Security xác thực credentials
   ↓
3. Tạo Session (lưu SecurityContext)
   ↓
4. Server trả về JSESSIONID cookie
   ↓
5. Browser tự động gửi cookie ở mỗi request
   ↓
6. Spring Security kiểm tra session → Cho phép/Từ chối



API Endpoints

Public (Không cần login)
GET  /api/v1/auth/login     → "Login successful!"
GET  /api/v1/auth/register  → "Registration successful!"

Protected (Cần login + role)
GET  /v1/admin/vip          → Chỉ ADMIN vào được
GET  /v1/admin/normal       → ADMIN + USER vào được
GET  /v1/admin/info         → Xem thông tin user hiện tại

Form Login (Built-in)
GET  /login                 → Hiển thị form đăng nhập
POST /login                 → Xử lý đăng nhập
GET  /logout                → Đăng xuất



🔐 Quy Trình Đăng Nhập & Truy Cập

Lần đầu truy cập (chưa login)
1. GET http://localhost:8080/v1/admin/vip
   
2. Spring Security Filter Chain kiểm tra:
   - URL này có trong permitAll()? ❌ KHÔNG
   - User đã login? ❌ KHÔNG
   
3. → Redirect to /login (hiển thị form)


Sau khi đăng nhập
1. POST /login
   - username: admin
   - password: 123
   
2. Spring Security xác thực:
   - Tìm user "admin" trong UserDetailsService ✅
   - Kiểm tra password ✅
   - Tạo Authentication object
   
3. Lưu vào SecurityContext & Session
   - JSESSIONID → Cookie
   
4. Redirect back to original URL


Truy cập endpoint bảo vệ (đã login)
1. GET http://localhost:8080/v1/admin/vip
   (Header: Cookie: JSESSIONID=ABC123...)
   
2. Spring Security kiểm tra:
   - Có session hợp lệ? ✅ CÓ
   - Lấy SecurityContext từ session
   - User có role ADMIN? ✅ CÓ
   
3. → 200 OK "Welcome to VIP zone!"


📊 Bảng So Sánh Quyền Truy Cập
Endpoint	        Public	Admin	User	Chưa login
/api/v1/auth/login	✅	    ✅	 ✅	      ✅
/v1/admin/vip	    ❌	    ✅ 	 ❌	      🔄 redirect
/v1/admin/normal	❌	    ✅ 	 ✅	      🔄 redirect
/v1/admin/info	    ❌	    ✅	 ✅	      🔄 redirect


💡 Kiến Thức Cần Nhớ
Filter Chain - Spring Security kiểm tra mỗi request qua một chuỗi filter
SecurityContext - Lưu thông tin authentication của user hiện tại
Session - Thay vì gửi username/password ở mỗi request, chỉ gửi JSESSIONID
permitAll() vs authenticated() - Quyết định ai được vào endpoint nào
@RolesAllowed - Kiểm tra quyền ở method level (cần @EnableMethodSecurity)



✅ Checklist Kiến Thức
 Hiểu Authentication vs Authorization
 Hiểu Roles và Authorities
 Biết cách cấu hình SecurityConfig
 Biết permitAll() vs authenticated() có điểm khác gì
 Biết dùng @RolesAllowed annotation
 Hiểu cách Session hoạt động
 Biết cách lấy thông tin user từ SecurityContext
 Biết lỗi "pattern must start with a /" là gì

