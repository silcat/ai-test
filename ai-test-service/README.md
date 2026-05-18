# ai-test-service/

> ⚠️ 本文件夹内任何模块的新增/删除/职责变更，
> 必须同步更新本文件，并检查是否需更新 ../README.md。

## 架构

Service 层：Spring Boot 微服务集合，每个子模块是一个可独立部署的 Spring Boot 应用。

## 公共依赖

- `spring-boot-starter-web`
- `spring-boot-starter-test`

## 模块清单

| 模块 | 职责 | 端口 | Spring 应用类 |
|------|------|------|---------------|
| `ai-test-demo` | Demo 示例微服务 | 8200 | `DemoApplication` |
