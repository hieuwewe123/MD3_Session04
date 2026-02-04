package org.example.session04.dto;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    // Constructor cho thành công (có data)
    public static <T> ApiResponse<T> success(String message, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = true;
        response.message = message;
        response.data = data;
        return response;
    }

    // Constructor cho thành công (không có data)
    public static <T> ApiResponse<T> success(String message) {
        return success(message, null);
    }

    // Constructor cho lỗi
    public static <T> ApiResponse<T> error(String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = false;
        response.message = message;
        response.data = null;
        return response;
    }

    // Getters
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public T getData() { return data; }
}