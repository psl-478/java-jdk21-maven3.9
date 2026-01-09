package com.example.util;

/**
 * 字符串工具类
 */
public class StringUtils {

    private StringUtils() {
        // 工具类，防止实例化
    }

    /**
     * 反转字符串
     */
    public static String reverse(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return new StringBuilder(input).reverse().toString();
    }

    /**
     * 检查是否为回文
     */
    public static boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        String cleaned = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        String reversed = reverse(cleaned);
        return cleaned.equals(reversed);
    }

    /**
     * 使用字符串模板格式化（JDK 21 预览特性）
     */
    public static String formatGreeting(String name, int score) {
        return STR."欢迎 \{name}，您的得分是: \{score}";
    }

    /**
     * 生成随机字符串
     */
    public static String generateRandomString(int length) {
        if (length <= 0) {
            return "";
        }

        var random = new java.util.Random();
        var symbols = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        var builder = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            builder.append(symbols.charAt(random.nextInt(symbols.length())));
        }

        return builder.toString();
    }
}