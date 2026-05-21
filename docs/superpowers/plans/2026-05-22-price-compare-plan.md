# 电商商品比价工具 — 实现计划

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 构建一个面向个人消费者的跨平台电商比价 Web 工具，用户搜索商品 → 查看京东/淘宝/拼多多混合结果流 → 勾选商品创建比价组 → 横向对比表格中查看价格和规格差异。

**Architecture:** Vue 3 + TypeScript 前端（Vite），Spring Boot 2.7 后端（Maven 多模块），MySQL 数据库（FULLTEXT + ngram），Python Flask 爬虫独立服务。匿名用户体系，缓存优先搜索，异步抓取队列，每日凌晨全量刷新。

**Tech Stack:** Vue 3 + TS + Vite + Pinia + Vue Router | Spring Boot 2.7 + MyBatis-Plus + MySQL 8 | Python 3 + Flask + Playwright | JUnit 5 + Mockito (TDD for core modules)

---

## 第一部分：项目脚手架

### Task 1: 后端 Maven 模块 — ai-test-compare-api

**Files:**
- Create: `ai-test-service-api/ai-test-compare-api/pom.xml`
- Create: `ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/dto/.gitkeep`
- Create: `ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/vo/.gitkeep`
- Create: `ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/request/.gitkeep`
- Modify: `ai-test-service-api/pom.xml` (add module)

- [ ] **Step 1: 创建 api 模块 POM**

`ai-test-service-api/ai-test-compare-api/pom.xml`:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.example</groupId>
        <artifactId>ai-test-service-api</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>

    <artifactId>ai-test-compare-api</artifactId>
    <packaging>jar</packaging>
</project>
```

- [ ] **Step 2: 创建包目录结构**

```bash
mkdir -p ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/dto
mkdir -p ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/vo
mkdir -p ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/request
mkdir -p ai-test-service-api/ai-test-compare-api/src/main/java/org/example/compare/enums
```

- [ ] **Step 3: 注册 module**

在 `ai-test-service-api/pom.xml` 的 `<modules>` 中添加 `<module>ai-test-compare-api</module>`。

- [ ] **Step 4: 编译验证**

```bash
mvn compile -pl ai-test-service-api/ai-test-compare-api -am
```
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add ai-test-service-api/ai-test-compare-api ai-test-service-api/pom.xml
git commit -m "feat: scaffold ai-test-compare-api module"
```

---

### Task 2: 后端 Maven 模块 — ai-test-compare

**Files:**
- Create: `ai-test-service/ai-test-compare/pom.xml`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/CompareApplication.java`
- Create: `ai-test-service/ai-test-compare/src/main/resources/application.yml`
- Create: `ai-test-service/ai-test-compare/src/main/resources/banner.txt`
- Create: `ai-test-service/ai-test-compare/Dockerfile`
- Modify: `ai-test-service/pom.xml` (add module)

- [ ] **Step 1: 创建 service 模块 POM**

`ai-test-service/ai-test-compare/pom.xml`:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.example</groupId>
        <artifactId>ai-test-service</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>

    <artifactId>ai-test-compare</artifactId>
    <packaging>jar</packaging>

    <dependencies>
        <dependency>
            <groupId>org.example</groupId>
            <artifactId>ai-test-compare-api</artifactId>
            <version>${project.parent.version}</version>
        </dependency>
        <dependency>
            <groupId>com.baomidou</groupId>
            <artifactId>mybatis-plus-boot-starter</artifactId>
            <version>3.5.5</version>
        </dependency>
        <dependency>
            <groupId>mysql</groupId>
            <artifactId>mysql-connector-java</artifactId>
            <version>8.0.33</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

- [ ] **Step 2: 创建启动类**

`ai-test-service/ai-test-compare/src/main/java/org/example/compare/CompareApplication.java`:
```java
package org.example.compare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CompareApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompareApplication.class, args);
    }

}
```

- [ ] **Step 3: 创建 application.yml**

`ai-test-service/ai-test-compare/src/main/resources/application.yml`:
```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/price_compare?useUnicode=true&characterEncoding=utf8mb4&serverTimezone=Asia/Shanghai
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver

mybatis-plus:
  mapper-locations: classpath*:/mapper/**/*.xml
  global-config:
    db-config:
      id-type: auto
      logic-delete-field: deleted
      logic-delete-value: 1
      logic-not-delete-value: 0
```

- [ ] **Step 4: 注册 module**

在 `ai-test-service/pom.xml` 的 `<modules>` 中添加 `<module>ai-test-compare</module>`。

- [ ] **Step 5: 编译验证**

```bash
mvn compile -pl ai-test-service/ai-test-compare -am
```
Expected: BUILD SUCCESS

- [ ] **Step 6: Commit**

```bash
git add ai-test-service/ai-test-compare ai-test-service/pom.xml
git commit -m "feat: scaffold ai-test-compare service module"
```

---

### Task 3: 前端 Vue 项目脚手架

**Files:**
- Create: `price-compare-web/` (entire Vite + Vue 3 project)

- [ ] **Step 1: 用 Vite 创建项目**

```bash
npm create vite@latest price-compare-web -- --template vue-ts
cd price-compare-web
npm install
```

- [ ] **Step 2: 安装依赖**

```bash
cd price-compare-web
npm install vue-router@4 pinia axios
npm install -D @types/node
```

- [ ] **Step 3: 配置 Vite dev proxy**

`price-compare-web/vite.config.ts`:
```typescript
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { resolve } from 'path'

export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src'),
    },
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
})
```

- [ ] **Step 4: 创建目录结构**

```bash
mkdir -p src/{views,components,stores,api,types,router,assets}
```

- [ ] **Step 5: 验证启动**

```bash
npm run dev
```
访问 http://localhost:5173，确认 Vite + Vue 默认页正常渲染。

- [ ] **Step 6: Commit**

```bash
cd price-compare-web
git init
git add -A
git commit -m "feat: scaffold Vue 3 + TS frontend project"
```

---

## 第二部分：数据库 & 实体层

### Task 4: 数据库 Schema

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/resources/db/schema.sql`

- [ ] **Step 1: 编写建表 SQL**

`ai-test-service/ai-test-compare/src/main/resources/db/schema.sql`:
```sql
CREATE DATABASE IF NOT EXISTS price_compare
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE price_compare;

CREATE TABLE product (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(500) NOT NULL COMMENT '商品名称',
  platform VARCHAR(20) NOT NULL COMMENT 'jd/taobao/pdd',
  price DECIMAL(10,2) NOT NULL COMMENT '当前价格',
  spec_json JSON COMMENT '规格键值对',
  url VARCHAR(1000) NOT NULL COMMENT '原始链接',
  image_url VARCHAR(1000) COMMENT '商品图片',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_platform (platform),
  FULLTEXT INDEX ft_name (name) WITH PARSER ngram
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE price_snapshot (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  product_id BIGINT NOT NULL,
  price DECIMAL(10,2) NOT NULL COMMENT '快照价格',
  captured_at DATETIME NOT NULL COMMENT '抓取时间',
  INDEX idx_product_captured (product_id, captured_at DESC),
  FOREIGN KEY (product_id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE anonymous_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_token VARCHAR(64) NOT NULL UNIQUE COMMENT '匿名标识',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE comparison_group (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL COMMENT '关联 anonymous_user',
  name VARCHAR(200) NOT NULL COMMENT '比价组名称(默认取第一个商品名)',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  deleted TINYINT DEFAULT 0 COMMENT '逻辑删除',
  INDEX idx_user (user_id),
  FOREIGN KEY (user_id) REFERENCES anonymous_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE comparison_item (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  group_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  sort_order INT DEFAULT 0 COMMENT '排序',
  UNIQUE KEY uk_group_product (group_id, product_id),
  FOREIGN KEY (group_id) REFERENCES comparison_group(id),
  FOREIGN KEY (product_id) REFERENCES product(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE crawl_queue (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  keyword VARCHAR(200) NOT NULL COMMENT '搜索关键词',
  status VARCHAR(20) DEFAULT 'pending' COMMENT 'pending/processing/done',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
  processed_at DATETIME,
  INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
```

- [ ] **Step 2: 执行建表**

```bash
mysql -u root -proot < ai-test-service/ai-test-compare/src/main/resources/db/schema.sql
```

- [ ] **Step 3: Commit**

```bash
git add ai-test-service/ai-test-compare/src/main/resources/db/schema.sql
git commit -m "feat: add database schema for price compare"
```

---

### Task 5: 实体类 & Mapper（Product 模块）

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/Product.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/PriceSnapshot.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/ProductMapper.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/PriceSnapshotMapper.java`

- [ ] **Step 1: 创建 Product 实体**

`ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/Product.java`:
```java
package org.example.compare.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("product")
public class Product {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String platform;
    private BigDecimal price;
    private String specJson;
    private String url;
    private String imageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getSpecJson() { return specJson; }
    public void setSpecJson(String specJson) { this.specJson = specJson; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

- [ ] **Step 2: 创建 PriceSnapshot 实体**

（类似结构，字段 id、productId、price、capturedAt）

- [ ] **Step 3: 创建 Mapper 接口**

`ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/ProductMapper.java`:
```java
package org.example.compare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.compare.entity.Product;
import java.util.List;

public interface ProductMapper extends BaseMapper<Product> {

    @Select("SELECT * FROM product WHERE MATCH(name) AGAINST(#{keyword} IN NATURAL LANGUAGE MODE)")
    List<Product> searchByKeyword(@Param("keyword") String keyword);
}
```

PriceSnapshotMapper 类似，继承 BaseMapper<PriceSnapshot>。

- [ ] **Step 4: 编译验证**

```bash
mvn compile -pl ai-test-service/ai-test-compare -am
```

- [ ] **Step 5: Commit**

---

## 第三部分：TDD 核心模块 — Product 管理

### Task 6: ProductService 测试先行

**Files:**
- Create: `ai-test-service/ai-test-compare/src/test/java/org/example/compare/service/ProductServiceTest.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/ProductService.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/impl/ProductServiceImpl.java`

- [ ] **Step 1: 编写 ProductService 接口**

`ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/ProductService.java`:
```java
package org.example.compare.service;

import org.example.compare.entity.Product;
import java.util.List;

public interface ProductService {

    List<Product> search(String keyword);

    Product save(Product product);

    void refreshPrice(Long productId, java.math.BigDecimal newPrice);
}
```

- [ ] **Step 2: 编写失败测试 — searchByKeyword 返回匹配结果**

`ai-test-service/ai-test-compare/src/test/java/org/example/compare/service/ProductServiceTest.java`:
```java
package org.example.compare.service;

import org.example.compare.entity.Product;
import org.example.compare.mapper.ProductMapper;
import org.example.compare.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductMapper productMapper;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productMapper);
    }

    @Test
    void shouldReturnProductsMatchingKeyword() {
        Product p1 = new Product();
        p1.setId(1L);
        p1.setName("iPhone 16 Pro Max 256G");
        p1.setPlatform("jd");
        p1.setPrice(new BigDecimal("9499"));

        when(productMapper.searchByKeyword("iPhone"))
                .thenReturn(List.of(p1));

        List<Product> result = productService.search("iPhone");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).contains("iPhone");
    }
}
```

- [ ] **Step 3: 运行测试确认失败**

```bash
mvn test -pl ai-test-service/ai-test-compare -Dtest=ProductServiceTest
```
Expected: FAIL — ProductServiceImpl 尚未创建

- [ ] **Step 4: 编写最小实现让测试通过**

`ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/impl/ProductServiceImpl.java`:
```java
package org.example.compare.service.impl;

import org.example.compare.entity.Product;
import org.example.compare.mapper.ProductMapper;
import org.example.compare.service.ProductService;
import java.math.BigDecimal;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    public List<Product> search(String keyword) {
        return productMapper.searchByKeyword(keyword);
    }

    @Override
    public Product save(Product product) {
        productMapper.insert(product);
        return product;
    }

    @Override
    public void refreshPrice(Long productId, BigDecimal newPrice) {
        Product p = productMapper.selectById(productId);
        if (p != null) {
            p.setPrice(newPrice);
            productMapper.updateById(p);
        }
    }
}
```

- [ ] **Step 5: 运行测试确认通过**

```bash
mvn test -pl ai-test-service/ai-test-compare -Dtest=ProductServiceTest
```
Expected: PASS

- [ ] **Step 6: Commit**

---

### Task 7: ProductController（TDD）

**Files:**
- Create: `ai-test-service/ai-test-compare/src/test/java/org/example/compare/controller/ProductControllerTest.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/controller/ProductController.java`

- [ ] **Step 1: 编写 ProductController 集成测试**

使用 @WebMvcTest + MockMvc，模拟 GET /api/products/search?q=iPhone 返回 200 + JSON 数组。

- [ ] **Step 2: 运行测试确认失败**

- [ ] **Step 3: 实现 ProductController**

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam("q") String keyword) {
        return productService.search(keyword);
    }
}
```

- [ ] **Step 4: 测试通过**

- [ ] **Step 5: Commit**

---

## 第四部分：TDD 核心模块 — 比价组管理

### Task 8: ComparisonGroupService 测试先行

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/ComparisonGroup.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/ComparisonItem.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/ComparisonGroupMapper.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/ComparisonItemMapper.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/ComparisonGroupService.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/impl/ComparisonGroupServiceImpl.java`
- Create: `ai-test-service/ai-test-compare/src/test/java/org/example/compare/service/ComparisonGroupServiceTest.java`

- [ ] **Step 1: 创建实体类和 Mapper**

ComparisonGroup: id, userId, name, createdAt, updatedAt, deleted
ComparisonItem: id, groupId, productId, sortOrder

Mapper 继承 BaseMapper。

- [ ] **Step 2: 编写 Service 接口**

```java
public interface ComparisonGroupService {
    ComparisonGroup create(Long userId, String name, List<Long> productIds);
    List<ComparisonGroup> listByUser(Long userId);
    ComparisonGroup getDetail(Long groupId);
    void delete(Long groupId);
}
```

- [ ] **Step 3: 编写失败测试 — create group**

测试 create 返回包含正确 productIds 的比价组。

- [ ] **Step 4: 实现 ComparisonGroupServiceImpl**

create() 方法执行: insert comparison_group → for each productId insert comparison_item。

- [ ] **Step 5: 运行测试通过**

- [ ] **Step 6: Commit**

---

### Task 9: ComparisonGroupController（TDD）

- [ ] **Step 1-5: 同 ProductController 模式**

端点:
- POST /api/comparison-groups — 请求体 { userId, name, productIds }
- GET /api/comparison-groups?userId=X — 返回用户所有比价组
- GET /api/comparison-groups/{id} — 返回比价组详情（含关联 product）
- DELETE /api/comparison-groups/{id} — 逻辑删除

---

## 第五部分：薄层模块（非 TDD）

### Task 10: 匿名用户模块

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/AnonymousUser.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/AnonymousUserMapper.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/UserSessionService.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/interceptor/UserSessionInterceptor.java`

- [ ] **Step 1: 实现 UserSessionService**

```java
@Service
public class UserSessionService {

    private final AnonymousUserMapper userMapper;

    public String getOrCreateToken(HttpServletRequest request) {
        String token = request.getHeader("X-User-Token");
        if (token != null && userMapper.selectOne(
                new LambdaQueryWrapper<AnonymousUser>().eq(AnonymousUser::getUserToken, token)) != null) {
            return token;
        }
        String newToken = UUID.randomUUID().toString().replace("-", "");
        AnonymousUser user = new AnonymousUser();
        user.setUserToken(newToken);
        userMapper.insert(user);
        return newToken;
    }
}
```

- [ ] **Step 2: 实现拦截器**

拦截所有 /api/** 请求，从 Header 读取 X-User-Token，不存在则生成新 token 放入响应 Header。将 token 写入 request attribute 供后续使用。

- [ ] **Step 3: 注册拦截器**

在 WebMvcConfigurer 中注册。

---

### Task 11: 抓取队列模块

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/entity/CrawlQueue.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/mapper/CrawlQueueMapper.java`
- Create: `ai-test-service/ai-test-compare/src/main/java/org/example/compare/service/CrawlQueueService.java`

- [ ] **Step 1: 实现入队逻辑**

搜索时如果 MySQL FULLTEXT 查询结果为空，自动将 keyword 写入 crawl_queue（status=pending）。

- [ ] **Step 2: 实现定时任务骨架**

```java
@Component
public class CrawlScheduler {

    @Scheduled(cron = "0 0 3 * * ?") // 凌晨 3 点
    public void dailyFullUpdate() {
        // 遍历所有 product，调用 Python 爬虫刷新价格
    }
}
```

主类添加 `@EnableScheduling`。

---

## 第六部分：Python 爬虫服务

### Task 12: Flask 爬虫服务搭建

**Files:**
- Create: `crawler/requirements.txt`
- Create: `crawler/app.py`
- Create: `crawler/scraper.py`

- [ ] **Step 1: 创建 requirements.txt**

```
flask==3.0.0
playwright==1.40.0
requests==2.31.0
```

- [ ] **Step 2: 实现 Flask app**

`crawler/app.py`:
```python
from flask import Flask, request, jsonify
from scraper import search_products, refresh_product, batch_update

app = Flask(__name__)

@app.route('/scrape/search')
def scrape_search():
    keyword = request.args.get('keyword', '')
    results = search_products(keyword)
    return jsonify(results)

@app.route('/scrape/refresh', methods=['POST'])
def scrape_refresh():
    data = request.get_json()
    result = refresh_product(data['url'], data['platform'])
    return jsonify(result)

@app.route('/scrape/batch-update', methods=['POST'])
def scrape_batch_update():
    data = request.get_json()
    results = batch_update(data['products'])
    return jsonify(results)

if __name__ == '__main__':
    app.run(port=5000)
```

- [ ] **Step 3: 实现 scraper.py 骨架**

```python
def search_products(keyword):
    """Search keyword on JD, Taobao, PDD and return aggregated results."""
    # MVP: return mock data matching the API contract
    pass

def refresh_product(url, platform):
    """Visit product page and extract current price."""
    pass

def batch_update(products):
    """Batch refresh prices for multiple products."""
    pass
```

MVP 阶段 scraper 返回 mock 数据，后续替换为 Playwright 真实页面抓取。

---

## 第七部分：前端页面

### Task 13: TypeScript 类型定义 & API 封装

**Files:**
- Create: `price-compare-web/src/types/index.ts`
- Create: `price-compare-web/src/api/index.ts`
- Create: `price-compare-web/src/api/product.ts`
- Create: `price-compare-web/src/api/comparison.ts`

- [ ] **Step 1: 定义类型**

```typescript
// src/types/index.ts
export interface PlatformPrice {
  platform: 'jd' | 'taobao' | 'pdd'
  price: number
  url: string
}

export interface Product {
  id: number
  name: string
  platform: 'jd' | 'taobao' | 'pdd'
  price: number
  specJson: Record<string, string>
  url: string
  imageUrl: string
  updatedAt: string
}

export interface ComparisonGroup {
  id: number
  name: string
  products: Product[]
  createdAt: string
}
```

- [ ] **Step 2: 封装 API 调用**

```typescript
// src/api/product.ts
import axios from 'axios'

const api = axios.create({ baseURL: '/api' })

export function searchProducts(keyword: string): Promise<Product[]> {
  return api.get('/products/search', { params: { q: keyword } }).then(r => r.data)
}
```

```typescript
// src/api/comparison.ts
import axios from 'axios'

const api = axios.create({ baseURL: '/api' })

export function createGroup(userId: number, name: string, productIds: number[]) {
  return api.post('/comparison-groups', { userId, name, productIds })
}

export function listGroups(userId: number): Promise<ComparisonGroup[]> {
  return api.get('/comparison-groups', { params: { userId } }).then(r => r.data)
}

export function getGroupDetail(id: number): Promise<ComparisonGroup> {
  return api.get(`/comparison-groups/${id}`).then(r => r.data)
}

export function deleteGroup(id: number) {
  return api.delete(`/comparison-groups/${id}`)
}
```

---

### Task 14: 路由 & Pinia 状态管理

**Files:**
- Create: `price-compare-web/src/router/index.ts`
- Create: `price-compare-web/src/stores/user.ts`
- Create: `price-compare-web/src/stores/comparison.ts`
- Modify: `price-compare-web/src/main.ts` (注册 router + pinia)
- Modify: `price-compare-web/src/App.vue` (router-view)

- [ ] **Step 1: 配置路由**

```typescript
// src/router/index.ts
import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'search', component: () => import('@/views/SearchView.vue') },
    { path: '/compare/:id', name: 'compare', component: () => import('@/views/CompareView.vue') },
    { path: '/comparisons', name: 'comparisons', component: () => import('@/views/ComparisonsView.vue') },
  ],
})

export default router
```

- [ ] **Step 2: 创建 user store**

```typescript
// src/stores/user.ts
import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('userToken') || '')

  function getToken() {
    if (!token.value) {
      token.value = crypto.randomUUID()
      localStorage.setItem('userToken', token.value)
    }
    return token.value
  }

  return { token, getToken }
})
```

- [ ] **Step 3: 创建 comparison store**

```typescript
// src/stores/comparison.ts
import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { Product, ComparisonGroup } from '@/types'
import { listGroups, getGroupDetail, createGroup, deleteGroup } from '@/api/comparison'
import { useUserStore } from './user'

export const useComparisonStore = defineStore('comparison', () => {
  const groups = ref<ComparisonGroup[]>([])
  const selectedProducts = ref<Product[]>([])
  const currentGroup = ref<ComparisonGroup | null>(null)

  function toggleProduct(product: Product) {
    const idx = selectedProducts.value.findIndex(p => p.id === product.id)
    if (idx >= 0) {
      selectedProducts.value.splice(idx, 1)
    } else {
      selectedProducts.value.push(product)
    }
  }

  function isSelected(productId: number): boolean {
    return selectedProducts.value.some(p => p.id === productId)
  }

  async function createComparisonGroup(name: string) {
    const userId = 1 // 后续替换为真实 userId
    const productIds = selectedProducts.value.map(p => p.id)
    await createGroup(userId, name, productIds)
    selectedProducts.value = []
  }

  async function fetchGroups(userId: number) {
    groups.value = await listGroups(userId)
  }

  async function fetchGroupDetail(id: number) {
    currentGroup.value = await getGroupDetail(id)
  }

  return {
    groups, selectedProducts, currentGroup,
    toggleProduct, isSelected, createComparisonGroup,
    fetchGroups, fetchGroupDetail,
  }
})
```

---

### Task 15: 搜索页 SearchView

**Files:**
- Create: `price-compare-web/src/views/SearchView.vue`
- Create: `price-compare-web/src/components/SearchBar.vue`
- Create: `price-compare-web/src/components/ProductCard.vue`

- [ ] **Step 1: SearchBar 组件**

```vue
<template>
  <div class="search-bar">
    <input
      v-model="keyword"
      type="text"
      placeholder="输入商品名称，如 iPhone 16 Pro Max"
      @keyup.enter="$emit('search', keyword)"
    />
    <button @click="$emit('search', keyword)">搜索</button>
  </div>
</template>
```

- [ ] **Step 2: ProductCard 组件**

每个搜索结果卡片显示：商品图片、名称、平台标签（京东/淘宝/拼多多图标）、价格、规格摘要、勾选框。

- [ ] **Step 3: SearchView 主页面**

组合 SearchBar + 搜索结果列表（ProductCard 循环渲染）+ 底部固定栏显示已选数量和"创建比价组"按钮。

---

### Task 16: 对比视图 CompareView

**Files:**
- Create: `price-compare-web/src/views/CompareView.vue`
- Create: `price-compare-web/src/components/CompareTable.vue`

- [ ] **Step 1: CompareTable 组件**

表格布局：行为属性（名称、价格、各规格维度），列为各平台商品。使用 `<table>` 渲染。

- 跨平台相同规格的单元格正常显示
- 跨平台不同规格的单元格高亮（黄色背景）
- 价格旁显示"更新于 X 小时前"
- 每行商品名称可点击跳转到原始电商链接

- [ ] **Step 2: "刷新价格"按钮**

每个平台列顶部有刷新按钮，点击触发 POST /scrape/refresh。

- [ ] **Step 3: CompareView 页面**

接收路由参数 id，调用 fetchGroupDetail，渲染 CompareTable。

---

### Task 17: 我的比价页 ComparisonsView

**Files:**
- Create: `price-compare-web/src/views/ComparisonsView.vue`

- [ ] **Step 1: 实现比价组列表**

以卡片列表展示用户所有比价组，每张卡片显示：比价组名称、包含商品数、创建时间、"查看对比"按钮、"删除"按钮。

---

## 第八部分：种子数据 & 集成

### Task 18: 种子数据

**Files:**
- Create: `ai-test-service/ai-test-compare/src/main/resources/db/seed.sql`

- [ ] **Step 1: 写入 10 款热门 3C 商品种子数据**

覆盖 iPhone、华为、小米手机，每款在京东/淘宝/拼多多各有一行 product 记录。

---

### Task 19: 端到端集成验证

- [ ] 启动 MySQL，执行 schema.sql + seed.sql
- [ ] 启动 Spring Boot 后端（`mvn spring-boot:run -pl ai-test-service/ai-test-compare`）
- [ ] 启动 Vue 前端（`cd price-compare-web && npm run dev`）
- [ ] 访问 http://localhost:5173
- [ ] 验证：搜索 "iPhone" → 看到混合结果流 → 勾选 3 个商品 → 创建比价组 → 进入对比视图 → 表格横向对比价格和规格 → 确认跨平台规格差异高亮生效

---

## 执行顺序依赖

```
Part 1: Scaffolding (Task 1-3) ── 可并行
  │
Part 2: DB + Entities (Task 4-5) ── 顺序
  │
Part 3: Product TDD (Task 6-7) ── 顺序
  │
Part 4: Comparison TDD (Task 8-9) ── 顺序（可在 Part 3 后立即开始）
  │
Part 5: Thin Modules (Task 10-11) + Part 6: Python Crawler (Task 12) ── 可并行
  │
Part 7: Frontend (Task 13-17) ── 依赖 Part 3,4 的 API 契约
  │
Part 8: Integration (Task 18-19)
```
