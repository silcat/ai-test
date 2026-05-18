# ai-test-service-api/

> ⚠️ 本文件夹内任何 API 模块的新增/删除/接口变更，
> 必须同步更新本文件，并检查是否需更新 ../README.md。

## 架构

API 层：定义微服务对外暴露的 DTO、Entity、Feign 接口，供服务间调用和客户端引用。

## 公共依赖

- `spring-boot-starter-web`
- `spring-cloud-starter-openfeign`

## 模块清单

| 模块 | 职责 |
|------|------|
| `ai-test-demo-api` | Demo 服务的 API 定义（DTO/Entity/Feign） |
