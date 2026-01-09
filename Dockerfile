# 阶段1：构建
FROM maven:3.9.6-amazoncorretto-21 AS builder
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# 阶段2：运行时
FROM amazoncorretto:21.0.2-alpine3.19
WORKDIR /app

# 创建非 root 用户
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# 从构建阶段复制 JAR 文件
COPY --from=builder --chown=appuser:appgroup /app/target/*.jar app.jar

# 切换到非 root 用户
USER appuser

# 暴露端口
EXPOSE 8080

# 运行应用（启用 JDK 21 预览特性）
CMD ["java", "--enable-preview", "-jar", "app.jar"]
