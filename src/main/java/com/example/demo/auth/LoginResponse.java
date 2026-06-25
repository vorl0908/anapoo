package com.example.demo.auth;

public class LoginResponse {

    private boolean success;
    private String message;
    private UserInfo user;
    private String token;

    public LoginResponse() {
    }

    public LoginResponse(boolean success, String message, UserInfo user, String token) {
        this.success = success;
        this.message = message;
        this.user = user;
        this.token = token;
    }

    public static LoginResponse success(UserInfo user, String token) {
        return new LoginResponse(
                true,
                "로그인에 성공했습니다.",
                user,
                token
        );
    }

    public static LoginResponse fail(String message) {
        return new LoginResponse(
                false,
                message,
                null,
                null
        );
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public UserInfo getUser() {
        return user;
    }

    public String getToken() {
        return token;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUser(UserInfo user) {
        this.user = user;
    }

    public void setToken(String token) {
        this.token = token;
    }
}