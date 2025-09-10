package com.university.evaluation.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseResult<T> {
    private Integer code;
    private String msg;
    private T data;

    // --- 成功相关的静态方法 ---
    public static <T> ResponseResult<T> success(String msg, T data) {
        return new ResponseResult<>(200, msg, data);
    }
    public static <T> ResponseResult<T> success(T data) {
        return new ResponseResult<>(200, "操作成功", data);
    }
    public static <T> ResponseResult<T> success(String msg) {
        return new ResponseResult<>(200, msg, null);
    }
    public static <T> ResponseResult<T> success() {
        return new ResponseResult<>(200, "操作成功", null);
    }

    // --- [MODIFIED] 失败相关的静态方法 ---
    public static <T> ResponseResult<T> failure(Integer code, String msg) {
        return new ResponseResult<>(code, msg, null);
    }
    public static <T> ResponseResult<T> failure(String msg) {
        return new ResponseResult<>(500, msg, null);
    }
}