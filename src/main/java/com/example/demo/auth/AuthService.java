package com.example.demo.auth;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private String demoEmail = "aaa@example.com";
    private String demoPassword = "1234";

    public boolean checkEmail(String email) {
        return demoEmail.equals(email);
    }

    public LoginResponse login(LoginRequest request) {
        if (request == null) {
            return LoginResponse.fail("요청 값이 올바르지 않습니다.");
        }

        String email = request.getEmail();
        String password = request.getPassword();

        if (email == null || email.isBlank()) {
            return LoginResponse.fail("이메일을 입력해 주세요.");
        }

        if (password == null || password.isBlank()) {
            return LoginResponse.fail("비밀번호를 입력해 주세요.");
        }

        if (!demoEmail.equals(email) || !demoPassword.equals(password)) {
            return LoginResponse.fail("이메일 또는 비밀번호가 일치하지 않습니다.");
        }

        UserInfo user = new UserInfo(
                1L,
                demoEmail,
                "이도훈",
                "USER"
        );

        String token = "demo-token-1234";

        return LoginResponse.success(user, token);
    }
}