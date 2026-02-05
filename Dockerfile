# --- 第一階段：編譯環境 (Build Stage) ---
# 使用原生 ARM64 的 JDK 映像檔以獲得最佳編譯效能
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# 1. 複製 Maven 封裝器與 pom.xml (利用 Docker layer cache 優化依賴下載)
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# 2. 下載依賴項 (這一步會被快取，除非 pom.xml 有變動)
# 注意：在 Windows/Mac 建立的 mvnw 可能會有換行符號問題，先執行 dos2unix (選用)
RUN ./mvnw dependency:go-offline

# 3. 複製原始碼並進行編譯
COPY src ./src
RUN ./mvnw clean package -DskipTests

# --- 第二階段：執行環境 (Run Stage) ---
# 使用更輕量的 JRE 映像檔作為最終運行環境
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# 從第一階段複製編譯好的 jar 檔
# 注意：jar 檔名需與 pom.xml 中的 artifactId 和 version 對應
COPY --from=build /app/target/mysystem-0.0.1-SNAPSHOT.jar app.jar

# 設定環境變數 (也可在 docker-compose 中覆蓋)
ENV JAVA_OPTS="-Xms512m -Xmx1024m"

# 暴露 Spring Boot 預設埠號
EXPOSE 8080

# 啟動應用程式
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]