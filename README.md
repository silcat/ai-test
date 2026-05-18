# ai-test

> ⚠️ 自指规则：任何模块的新增/删除/职责变更/API 变更，
> 必须在工作结束后同步更新：
> 1. 该文件头部的 @input/@output/@pos 注释
> 2. 该文件所在模块的 README.md
> 3. 所有受影响的父级 README.md
> 4. 本 README.md（如涉及全局模块清单变化）

## 项目概述

基于 Spring Boot 2.7 + Spring Cloud 2021 的 Maven 多模块微服务项目模板。

## 快速开始

```bash
mvn clean install -DskipTests
cd ai-test-service/ai-test-demo
mvn spring-boot:run
```

## 目录结构

| 目录 | 职责 |
|------|------|
| `ai-test-service/` | 微服务集合（pom） |
| `ai-test-service-api/` | API 定义集合（pom） |
| `doc/` | 项目文档 |
| `plugins/` | Codex 插件 |

## 模块清单

| 模块 | 类型 | 说明 |
|------|------|------|
| `ai-test-service` | pom | 微服务父模块，统一管理服务层依赖 |
| `ai-test-service-api` | pom | API 父模块，统一管理 API 层依赖 |
| `ai-test-demo` | jar | Demo 微服务（Spring Boot 应用，端口 8200） |
| `ai-test-demo-api` | jar | Demo API 定义（DTO/Entity/Feign 接口） |

## 技术栈

- Java 8
- Spring Boot 2.7.18
- Spring Cloud 2021.0.9 (OpenFeign)
- Maven
