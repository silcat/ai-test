# Maven 多模块初始化模板 Skill

用于在当前项目中按标准模板初始化新的 Maven 微服务模块和对应的 API 模块。

## 目录骨架

```
根项目/
├── pom.xml                                    # 根 POM（dependencyManagement + pluginManagement）
│
├── <项目名>-service/                          # packaging=pom（微服务集合）
│   ├── pom.xml                                # 公共依赖 + <modules> 声明
│   │
│   └── <项目名>-<业务>/                        # packaging=jar ─ 一个业务一个模块
│       ├── pom.xml
│       ├── Dockerfile
│       └── src/main/
│           ├── java/org/example/<pkg>/
│           │   ├── config/                    # [必]
│           │   ├── controller/                # [必]
│           │   ├── service/
│           │   │   └── impl/                  # [必]
│           │   ├── mapper/                    # [必]
│           │   ├── entity/                    # [必]
│           │   ├── feign/                     # [选]
│           │   ├── enums/                     # [必]
│           │   ├── utils/                     # [必]
│           │   ├── converter/                 # [必]
│           │   ├── excel/                     # [选]
│           │   ├── wrapper/                   # [必]
│           │   ├── exception/                 # [选]
│           │   ├── properties/                # [选]
│           │   ├── listener/                  # [选] consumer类模块
│           │   └── aspect/                    # [选]
│           └── resources/
│               ├── mapper/                    # [选]
│               ├── i18n/                      # [选]
│               └── META-INF/                  # [选]
│
└── <项目名>-service-api/                      # packaging=pom（API 集合）
    ├── pom.xml                                # 公共 API 依赖 + <modules> 声明
    │
    └── <项目名>-<业务>-api/                    # packaging=jar ─ 对应微服务的 API 定义
        ├── pom.xml
        └── src/main/java/org/example/<pkg>/
            ├── dto/                           # [必]
            ├── entity/                        # [必]
            ├── enums/                         # [必]
            ├── feign/                         # [必]
            ├── vo/                            # [必]
            ├── request/                       # [必]
            ├── constant/ 或 constants/        # [必]
            ├── utils/                         # [必]
            ├── exception/                     # [选]
            ├── wrapper/                       # [选]
            ├── config/                        # [选]
            └── handler/                       # [选]
```

## `<pkg>` 映射规则

| 业务类型 | 示例业务名 | 包路径 (org.example.*) |
|---------|-----------|----------------------|
| 独立业务 | device / i18n | `<name>` |
| consumer 类 | device-consumer | `<name>.consumer` |

## 微服务模块四个必带文件

### 启动类模板

```java
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyApplication.class, args);
    }

}
```

### application.yml 模板

```yaml
#服务器配置
server:
  port: 8200
```

### banner.txt 模板

### Dockerfile 模板

## 版本变量

| 变量 | 含义 | 示例值 |
|------|------|--------|
| `${project.parent.version}` | 父模块版本（本地模块间依赖） | — |

## 初始化检查清单

- [ ] 根 POM `<modules>` 声明 `<项目名>-service` / `<项目名>-service-api`
- [ ] 父模块 `pom.xml` 新增 `<module>example-<name></module>`
- [ ] 微服务 `pom.xml`：parent → `example-service`，依赖自身 `-api`
- [ ] API `pom.xml`：parent → `example-service-api`
- [ ] 启动类：`@SpringBootApplication`
- [ ] 资源文件：`application.yml`
- [ ] 目录嵌套：子模块在父目录内，不平铺
- [ ] 包路径按映射规则选择 `<pkg>`