# 构建阶段
FROM maven:3.8.5-openjdk-8 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# 打包（跳过测试）
RUN mvn clean package -DskipTests

# 运行阶段
FROM openjdk:8-jre-slim
WORKDIR /app
# 复制打包后的jar包
COPY --from=build /app/target/*.jar app.jar
# 设置中文编码
ENV LANG C.UTF-8
# 暴露端口
EXPOSE 8080
# 启动命令（支持环境变量配置）
ENTRYPOINT ["java", "-jar", "app.jar"]