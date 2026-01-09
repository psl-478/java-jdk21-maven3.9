package com.example.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 用户记录类 - 使用 JDK 14+ 记录类特性
 * @param name 姓名
 * @param email 邮箱
 * @param age 年龄
 */
public record User(
    String name,
    String email,
    int age
) {
    // 验证构造器
    @JsonCreator
    public User(
        @JsonProperty("name") String name,
        @JsonProperty("email") String email,
        @JsonProperty("age") int age
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("姓名不能为空");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("邮箱格式不正确");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("年龄必须在 0-150 之间");
        }

        this.name = name.strip();
        this.email = email.toLowerCase();
        this.age = age;
    }

    // 自定义方法
    public boolean isAdult() {
        return age >= 18;
    }

    public String displayInfo() {
        return STR."\{name} <\{email}> (\{age}岁)";
    }
}