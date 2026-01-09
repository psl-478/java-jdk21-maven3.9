package com.example;

import com.example.model.User;
import com.example.service.CalculatorService;
import com.example.util.StringUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 主程序 - 演示 JDK 21 特性
 */
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final CalculatorService calculator = new CalculatorService();

    public static void main(String[] args) {
        logger.info("🚀 应用程序启动 - JDK 21 演示");
        logger.info("Java 版本: {}", System.getProperty("java.version"));

        // 处理命令行参数
        if (args.length > 0) {
            logger.info("命令行参数: {}", List.of(args));
        }

        // 演示字符串模板（JDK 21 预览特性）
        demonstrateStringTemplates();

        // 演示记录模式（Record Patterns）
        demonstrateRecordPatterns();

        // 演示序列集合（Sequenced Collections）
        demonstrateSequencedCollections();

        // 演示虚拟线程（Virtual Threads）
        demonstrateVirtualThreads();

        // 使用服务类
        demonstrateServices();

        logger.info("✅ 应用程序执行完成");
    }

    /**
     * 演示字符串模板（JDK 21 预览特性）
     */
    private static void demonstrateStringTemplates() {
        logger.info("=== 演示字符串模板 ===");

        String name = "Java 开发者";
        int version = 21;

        // 传统方式
        String message1 = "欢迎使用 Java " + version + ", " + name + "!";
        logger.info("传统字符串拼接: {}", message1);

        // 字符串模板（预览特性）
        String message2 = STR."欢迎使用 Java \{version}, \{name}!";
        logger.info("字符串模板: {}", message2);

        // 多行字符串模板
        String jsonTemplate = STR."""
            {
                "name": "\{name}",
                "version": \{version},
                "timestamp": "\{LocalDateTime.now()}"
            }
            """;
        logger.info("JSON 模板:\n{}", jsonTemplate);
    }

    /**
     * 演示记录模式（Record Patterns）
     */
    private static void demonstrateRecordPatterns() {
        logger.info("=== 演示记录模式 ===");

        User user1 = new User("张三", "zhangsan@example.com", 25);
        User user2 = new User("李四", "lisi@example.com", 30);
        User user3 = new User("王五", "wangwu@example.com", 18);

        List<User> users = List.of(user1, user2, user3);

        // 使用记录模式处理用户
        for (User user : users) {
            // JDK 21 记录模式
            if (user instanceof User(String name, String email, int age)) {
                logger.info("用户: {}, 邮箱: {}, 年龄: {}", name, email, age);

                // 判断是否为成人
                if (age >= 18) {
                    logger.info("  -> 成年用户");
                }
            }
        }

        // 使用 switch 表达式和记录模式
        for (User user : users) {
            String category = switch (user) {
                case User(String name, String email, int age) when age < 20 -> "青少年";
                case User(String name, String email, int age) when age < 30 -> "青年";
                default -> "其他";
            };
            logger.info("{} 属于: {}", user.name(), category);
        }
    }

    /**
     * 演示序列集合（Sequenced Collections - JDK 21）
     */
    private static void demonstrateSequencedCollections() {
        logger.info("=== 演示序列集合 ===");

        // 序列列表
        List<String> sequencedList = List.of("A", "B", "C", "D", "E");

        // 新方法：获取第一个和最后一个元素
        logger.info("第一个元素: {}", sequencedList.getFirst());
        logger.info("最后一个元素: {}", sequencedList.getLast());

        // 序列集
        Set<String> sequencedSet = Set.of("Apple", "Banana", "Cherry");
        logger.info("集合: {}", sequencedSet);

        // 序列映射
        Map<Integer, String> sequencedMap = Map.of(
            1, "One",
            2, "Two",
            3, "Three"
        );

        // 新方法：获取第一个和最后一个条目
        logger.info("第一个条目: {}={}",
            sequencedMap.firstEntry().getKey(),
            sequencedMap.firstEntry().getValue());
        logger.info("最后一个条目: {}={}",
            sequencedMap.lastEntry().getKey(),
            sequencedMap.lastEntry().getValue());
    }

    /**
     * 演示虚拟线程（Virtual Threads - JDK 21）
     */
    private static void demonstrateVirtualThreads() {
        logger.info("=== 演示虚拟线程 ===");

        // 创建虚拟线程
        Thread virtualThread = Thread.ofVirtual()
            .name("virtual-thread-demo")
            .start(() -> {
                logger.info("虚拟线程执行中...");
                try {
                    Thread.sleep(100);
                    logger.info("虚拟线程完成任务");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

        try {
            virtualThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 批量创建虚拟线程
        List<Thread> threads = List.of(
            Thread.ofVirtual().name("vt-1").unstarted(() -> logger.info("虚拟线程 1")),
            Thread.ofVirtual().name("vt-2").unstarted(() -> logger.info("虚拟线程 2")),
            Thread.ofVirtual().name("vt-3").unstarted(() -> logger.info("虚拟线程 3"))
        );

        threads.forEach(Thread::start);
        threads.forEach(t -> {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    /**
     * 演示服务类功能
     */
    private static void demonstrateServices() {
        logger.info("=== 演示服务功能 ===");

        // 使用计算器服务
        int sum = calculator.add(10, 20, 30, 40);
        logger.info("加法结果: 10 + 20 + 30 + 40 = {}", sum);

        double average = calculator.average(10, 20, 30, 40, 50);
        logger.info("平均值: (10, 20, 30, 40, 50) = {}", average);

        // 使用字符串工具
        String text = "Hello, JDK 21!";
        String reversed = StringUtils.reverse(text);
        logger.info("字符串反转: '{}' -> '{}'", text, reversed);

        boolean isPalindrome = StringUtils.isPalindrome("racecar");
        logger.info("回文检查: 'racecar' -> {}", isPalindrome);

        // JSON 序列化
        try {
            User user = new User("测试用户", "test@example.com", 28);
            String json = objectMapper.writeValueAsString(user);
            logger.info("用户 JSON: {}", json);

            // 反序列化
            User deserialized = objectMapper.readValue(json, User.class);
            logger.info("反序列化用户: {}", deserialized);
        } catch (Exception e) {
            logger.error("JSON 处理错误", e);
        }
    }
}