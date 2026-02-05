package com.example.mysystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 啟動類別
 * @SpringBootApplication 是一個組合註解，包含：
 * 1. @Configuration: 宣告這是一個配置類別
 * 2. @EnableAutoConfiguration: 自動根據專案依賴配置環境 (如 Db2, Hibernate)
 * 3. @ComponentScan: 自動掃描同層級與子層級目錄下的 Controller, Service 等組件
 */
@SpringBootApplication
public class MySystemApplication {

    public static void main(String[] args) {
        // 啟動 Spring 應用程式的核心指令
        SpringApplication.run(MySystemApplication.class, args);
    }
}