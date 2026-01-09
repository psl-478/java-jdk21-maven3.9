package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;

/**
 * 计算器服务
 */
public class CalculatorService {
    private static final Logger logger = LoggerFactory.getLogger(CalculatorService.class);

    /**
     * 加法运算
     */
    public int add(int... numbers) {
        logger.debug("执行加法运算: {}", Arrays.toString(numbers));
        return Arrays.stream(numbers).sum();
    }

    /**
     * 平均值计算
     */
    public double average(int... numbers) {
        logger.debug("计算平均值: {}", Arrays.toString(numbers));
        return Arrays.stream(numbers)
            .average()
            .orElse(0.0);
    }

    /**
     * 计算阶乘
     */
    public long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("阶乘不能为负数");
        }
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    /**
     * 使用虚拟线程并行计算
     */
    public int parallelSum(int[] numbers) {
        try (var executor = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
            var tasks = Arrays.stream(numbers)
                .mapToObj(number -> (java.util.concurrent.Callable<Integer>) () -> {
                    logger.trace("处理数字: {}", number);
                    return number;
                })
                .toList();

            var results = executor.invokeAll(tasks);
            return results.stream()
                .mapToInt(future -> {
                    try {
                        return future.get();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .sum();
        } catch (Exception e) {
            throw new RuntimeException("并行计算失败", e);
        }
    }
}