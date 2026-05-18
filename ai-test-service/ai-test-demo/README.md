# ai-test-demo/

> ⚠️ 本模块内任何文件的新增/删除/职责变更，
> 必须同步更新本文件，并检查是否需更新 ../README.md。

## 架构

Spring Boot 微服务（端口 8200），属于 `ai-test-service` 下的 Demo 示例模块。

## 包结构

| 包 | 职责 |
|------|------|
| `config/` | Spring 配置类 |
| `controller/` | REST 控制器 |
| `service/impl/` | 业务逻辑层 |
| `mapper/` | 数据访问层 |
| `entity/` | 数据库实体 |
| `enums/` | 枚举定义 |
| `utils/` | 工具类 |
| `converter/` | 对象转换器 |
| `properties/` | 配置属性 |

## 应用入口

`DemoApplication.java` — `@SpringBootApplication`，主启动类。
