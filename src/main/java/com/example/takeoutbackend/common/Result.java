package com.example.takeoutbackend.common;

import lombok.Data;

@Data
public class Result<T> {

    /*
     * 状态码
     * */
    String code;

    /*
     * 消息内容
     * */
    String msg;

    /*
     * 返回数据
     */
    T data;


    /*
     * 成功带数据
     * */
    public static <T> Result<T> sucess(T data) {
        Result<T> result = new Result<>();
        result.setCode("200");
        result.setMsg("success");
        result.setData(data);
        return result;
    }

    /*
     * 成功不带数据
     * */
    public static <T> Result<T> sucess() {
        Result<T> result = new Result<>();
        result.setCode("0");
        result.setMsg("success");
        result.setData(null);
        return result;
    }

    // 失败
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode("500");
        result.setMsg(msg);
        return result;
    }

    // 自定义状态码的失败
    public static <T> Result<T> error(String code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

}
