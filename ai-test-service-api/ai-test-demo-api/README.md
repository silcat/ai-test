# ai-test-demo-api/

> ⚠️ 本模块内任何 API 定义的新增/删除/接口签名变更，
> 必须同步更新本文件，并检查是否需更新 ../README.md。

## 架构

Demo 服务的 API 定义模块，导出 DTO、Entity、Feign 接口供其他服务引用。

## 包结构

| 包            | 职责           |
|--------------|--------------|
| `respond/`   | 响应对象         |
| `enums/`     | 枚举定义         |
| `feign/`     | Feign 远程调用接口 |
| `vo/`        | 视图对象         |
| `request/`   | 请求对象         |
| `constant/`  | 常量定义         |
| `utils/`     | 工具类          |
| `exception/` | 异常定义         |
| `wrapper/`   | 响应包装器        |
| `config/`    | 配置类          |

