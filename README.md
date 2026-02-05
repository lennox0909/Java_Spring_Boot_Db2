# **全端開發筆記：Spring Boot \+ IBM Db2**

- for macOS with Silicon Chip 
- 與目前的 /workspaces 實際目錄結構完全同步，包含了從環境配置、後端 JPA 邏輯到前端 Fetch 串接的所有程式碼。

## **1\. 專案完整資料結構樹 (Project Structure)**

```shell
/workspaces
├── frontend
│   ├── index.html  # 介面檔案
│   ├── main.js     # 邏輯檔案 (Fetch API)
│   ├── package.json    # Node.js 套件定義
│   └── package-lock.json   # 套件版本鎖定
├── pom.xml     # Maven 依賴管理
├── project_tree.txt      # 目錄結構備份
├── src  （後端程式碼）
│   └── main
│       ├── java
│       │   └── com
│       │       └── example
│       │           └── mysystem
│       │               ├── controller
│       │               │   └── UserController.java     # REST API 控制器
│       │               ├── entity
│       │               │   ├── Member.java     # 主要使用的 Entity
│       │               │   └── User.java       # 備用或初始 Entity
│       │               ├── MySystemApplication.java
│       │               └── repository
│       │                   └── MemberRepository.java       # JPA 存取介面
│       └── resources
│           └── application.properties      # 資料庫連線配置
└── target      # 編譯產出目錄 (由 Maven 自動產生)
    ├── classes
    │   ├── application.properties
    │   └── com
    │       └── example
    │           └── mysystem
    │               ├── controller
    │               │   └── UserController.class
    │               ├── entity
    │               │   ├── Member.class
    │               │   └── User.class
    │               ├── MySystemApplication.class
    │               └── repository
    │                   └── MemberRepository.class
    ├── generated-sources
    │   └── annotations
    ├── maven-status
    │   └── maven-compiler-plugin
    │       └── compile
    │           └── default-compile
    │               ├── createdFiles.lst
    │               └── inputFiles.lst
    └── test-classes
```

## **2\. Environment 配置檔案**

### **2.1 pom.xml (Maven 依賴)**

包含 Spring Boot Web、JPA 以及最重要的 **IBM Db2 JCC 驅動程式**。

### **2.2 application.properties (資料庫連線)**

## **3\. 後端 Java 程式碼**

### **3.1 Member.java (主要 Entity)**


### **3.2 MemberRepository.java (Data Access)**


### **3.3 UserController.java (API 控制器)**


## **4\. 前端程式碼 (Frontend)**

### **4.1 frontend/index.html**


### **4.2 frontend/main.js**


## **5\. 部署與執行步驟**

1. **容器啟動**:  
   * 在 VS Code 按下 `Cmd`+`Shift`+`P` \-\> Dev Containers: Rebuild Container。  
   * **重要**: M2 模擬 x86 較慢，請確認 Docker Log 出現 (\*) Setup has completed. 後再進行下一步。可以使用指令 `docker logs -f db2_database` 監控啟動進度，直到看到 (\*) Setup has completed.。  
2. **前端環境初始化**:  
   * 進入 frontend 目錄執行 `npm install`。 (註：若您僅使用靜態 index.html 開啟且無外部套件需求，此步驟可視情況跳過。)  
3. **執行後端伺服器**:  
   * 在根目錄執行： `mvn spring-boot:run`。  
   * 觀察 Console，若出現 Hibernate: create table MEMBERS 代表資料庫連線成功並已完成資料表更新。  
4. **開啟前端測試**:  
   * 使用 VS Code 的 **Live Server** 開啟 `frontend/index.html`。  
   * 點擊「新增」測試資料流，並嘗試點擊紅色按鈕執行「刪除」。

