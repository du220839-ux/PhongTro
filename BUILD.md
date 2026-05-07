# 📚 Hướng dẫn Build & Run Ứng dụng

## ⚙️ Yêu cầu hệ thống

- **Java:** JDK 17+ (Adoptium Hotspot)
- **Server:** SQL Server 2019+
- **Database:** QL_khachsan

## 🔧 Cấu hình kết nối Database

File: `src/DAO/connection.java`

```java
private static final String DB_URL = "jdbc:sqlserver://localhost;databaseName=QL_khachsan;encrypt=true;trustServerCertificate=true;";
private static final String USER_NAME = "sa";
private static final String PASSWORD = "123456";
```

Sửa theo cấu hình của bạn.

## 📦 Compile & Build

### 🖥️ Trên Windows (Command Prompt/PowerShell)

```powershell
cd C:\Users\YourUser\Downloads\quanlyphongtro

# Compile with UTF-8 encoding (QUAN TRỌNG!)
javac -encoding UTF-8 ^
    -d build/classes ^
    -cp "lib/*" ^
    src/util/UITheme.java ^
    src/util/CurrencyUtil.java ^
    src/util/PasswordUtil.java ^
    src/DTO/*.java ^
    src/DAO/*.java ^
    src/BLL/*.java ^
    src/GUI/*.java

# Run application
java -cp "build/classes;lib/*" GUI.App
```

### 🐧 Trên Linux/macOS

```bash
cd ~/Downloads/quanlyphongtro

# Compile
javac -encoding UTF-8 \
    -d build/classes \
    -cp "lib/*" \
    src/util/UITheme.java \
    src/util/CurrencyUtil.java \
    src/util/PasswordUtil.java \
    src/DTO/*.java \
    src/DAO/*.java \
    src/BLL/*.java \
    src/GUI/*.java

# Run
java -cp "build/classes:lib/*" GUI.App
```

### 📝 Lệnh compile nhanh (All files)

```bash
# Windows
for /r src %f in (*.java) do javac -encoding UTF-8 -d build/classes -cp "lib/*" "%f"

# Linux/Mac
find src -name "*.java" -exec javac -encoding UTF-8 -d build/classes -cp "lib/*" {} \;
```

## ⚠️ Ghi chú quan trọng

### 1. Encoding UTF-8 bắt buộc
```
-encoding UTF-8
```
Nếu không có flag này, sẽ bị lỗi với ký tự tiếng Việt:
```
error: unmappable character (0x90) for encoding windows-1252
```

### 2. Classpath đúng
- Windows: dùng **dấu chấm phẩy (;)** để ngăn cách
- Linux/Mac: dùng **dấu hai chấm (:)** để ngăn cách

### 3. Thứ tự compile
Nên compile theo thứ tự:
1. `util/` (dependencies cho cả app)
2. `DTO/` (data models)
3. `DAO/` (database)
4. `BLL/` (business logic)
5. `GUI/` (user interface)

## ✅ Test Kết nối Database

Chạy lệnh:
```bash
java -cp "build/classes;lib/*" DAO.connection
```

Nếu kết nối thành công sẽ in ra thông báo.

## 🐛 Troubleshooting

### Lỗi: "javac: command not found"
```bash
# Cần add Java path vào PATH
# Windows:
set PATH=%PATH%;"C:\Program Files\Eclipse Adoptium\jdk-17.0.18.8-hotspot\bin"

# Linux/Mac:
export PATH=$PATH:~/adoptium/jdk-17.0.18.8/bin
```

### Lỗi: "Cannot find symbol"
- Kiểm tra import statements
- Build lại từ đầu (xóa `build/classes`)
- Đảm bảo classpath đúng với `lib/*`

### Lỗi: Connection refused
- Kiểm tra SQL Server đang chạy
- Kiểm tra connection string trong `connection.java`
- Ping localhost: `ping localhost`

### Lỗi: Ký tự tiếng Việt không hiển thị
- **Đảm bảo compile với `-encoding UTF-8`**
- File source phải lưu dưới encoding UTF-8
- Terminal/CMD phải support UTF-8

## 🚀 Chạy ứng dụng

```bash
java -cp "build/classes;lib/*" GUI.App
```

## 📋 Danh sách file JAR cần thiết

- `sqljdbc4.jar` - JDBC Driver cho SQL Server
- `sqljdbc_auth.dll/.so` - Authentication module

Các file này phải có trong thư mục `lib/`.

## 💡 Mẹo

### Gộp biên dịch + chạy trong 1 lệnh
```bash
# Windows
javac -encoding UTF-8 -d build/classes -cp "lib/*" src/util/*.java src/DTO/*.java src/DAO/*.java src/BLL/*.java src/GUI/*.java && java -cp "build/classes;lib/*" GUI.App

# Linux/Mac
javac -encoding UTF-8 -d build/classes -cp "lib/*" src/util/*.java src/DTO/*.java src/DAO/*.java src/BLL/*.java src/GUI/*.java && java -cp "build/classes:lib/*" GUI.App
```

### Thêm vào Makefile (nếu có)
```makefile
.PHONY: build run clean

build:
	mkdir -p build/classes
	javac -encoding UTF-8 -d build/classes -cp "lib/*" \
		src/util/*.java src/DTO/*.java src/DAO/*.java \
		src/BLL/*.java src/GUI/*.java

run: build
	java -cp "build/classes;lib/*" GUI.App

clean:
	rm -rf build/classes/*
```

---

**Chúc bạn compile thành công! 🎉**
