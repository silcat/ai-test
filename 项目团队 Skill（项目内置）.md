# 项目团队 Skill（项目内置）初始化规则

## 概述

项目团队 Skill 通过 Plugin + Marketplace 机制实现，存放在项目仓库内，团队成员 clone 后自动加载，无需手动安装。

## 目录结构

```
<项目根>/
├── .agents/
│   └── plugins/
│       └── marketplace.json          # 声明项目有哪些插件，控制加载策略
└── plugins/
    └── <插件名>/
        ├── .codex-plugin/
        │   └── plugin.json           # 插件元信息，skills 指向 ./skills/
        └── skills/
            └── <skill名>/
                ├── SKILL.md          # Skill 核心定义（必）
                ├── agents/
                │   └── openai.yaml   # 执行代理配置（必）
                └── references/       # 参考文档目录（选）
                    └── ...
```

---

## 初始化步骤

### 第 1 步：创建 marketplace.json

路径：`.agents/plugins/marketplace.json`

```json
{
  "name": "project-plugins",
  "plugins": [
    {
      "name": "<插件名>",
      "source": { "source": "local", "path": "./plugins/<插件名>" },
      "policy": {
        "installation": "INSTALLED_BY_DEFAULT",
        "authentication": "ON_INSTALL"
      },
      "category": "Productivity"
    }
  ]
}
```

| 字段 | 说明 |
|------|------|
| `name` | 插件市场名称，固定 `"project-plugins"` |
| `plugins[].name` | 插件唯一标识，与 `plugins/<插件名>` 目录名一致 |
| `plugins[].source.path` | 插件源码路径，相对于项目根目录 |
| `plugins[].policy.installation` | `INSTALLED_BY_DEFAULT` — 打开项目自动加载，无需手动安装 |
| `plugins[].category` | 在 Codex App 侧栏中的分组归类 |

### 第 2 步：创建 plugin.json

路径：`plugins/<插件名>/.codex-plugin/plugin.json`

```json
{
  "name": "<插件名>",
  "version": "1.0.0",
  "description": "<一句话描述插件的用途>",
  "skills": "./skills/"
}
```

- `skills` 指向 `./skills/` 目录，Codex 会扫描该目录下所有子目录中的 `SKILL.md`

### 第 3 步：编写 SKILL.md

路径：`plugins/<插件名>/skills/<skill名>/SKILL.md`

SKILL.md 是 Skill 的核心文件，包含：

- Skill 名称与用途说明
- 触发条件（什么时候应该使用这个 Skill）
- 完整的执行流程或规则
- 代码模板、配置模板等
- 检查清单

命名建议：
- 用英文小写 + 连字符，如 `maven-template`、`api-generator`
- 名称应能表达 Skill 的核心能力

### 第 4 步：创建代理配置

路径：`plugins/<插件名>/skills/<skill名>/agents/openai.yaml`

```yaml
name: <skill名>
description: <一句话描述>
tools: "*"
model: gpt-5.2
```

| 字段 | 说明 |
|------|------|
| `name` | 与 Skill 目录名一致 |
| `description` | Skill 用途简述 |
| `tools` | `"*"` 表示允许使用所有工具，也可指定工具列表 |
| `model` | 执行此 Skill 的默认模型 |

### 第 5 步：加入 Git 版本控制

```bash
git add .agents/ plugins/
git commit -m "feat: 添加项目团队 Skill：<skill名>"
git push
```

团队成员 clone/pull 后用 IDE 打开项目，Skill 自动可用。检查方式：在 Codex App 侧栏 → Skills 面板中应能看到对应的 Skill。

---

## 验证检查清单

- [ ] `.agents/plugins/marketplace.json` 存在且格式正确
- [ ] `plugins/<插件名>/.codex-plugin/plugin.json` 存在，`skills` 指向 `./skills/`
- [ ] `plugins/<插件名>/skills/<skill名>/SKILL.md` 存在，内容完整
- [ ] `plugins/<插件名>/skills/<skill名>/agents/openai.yaml` 存在
- [ ] `marketplace.json` 中 `installation` 设置为 `"INSTALLED_BY_DEFAULT"`
- [ ] `plugin.json` 中 `name` 与插件目录名一致
- [ ] 已 `git commit` 并 `git push`

---

## 常见问题

### Q: 什么时候用 AGENTS.md，什么时候用 Skill？

| 场景 | 用什么 | 位置 |
|------|--------|------|
| 项目规则/约定/工作区行为 | AGENTS.md | 项目根目录 |
| 跨项目可复用的个人能力 | Skill | `~/.codex/skills/` |
| 项目专用的领域知识/流程 | Plugin + Skill | 项目内 `plugins/` + `marketplace.json` |

**核心原则**：AGENTS.md 管"在这个项目里怎么做"，Skill 管"这个能力怎么用"。规则放 AGENTS.md，能力放 Skill。按职责分工，不按位置分工。

### Q: 如何新增一个业务 Skill？

在 `plugins/<插件名>/skills/` 下新建子目录，创建 `SKILL.md` 和 `agents/openai.yaml`，Codex 会自动识别。无需修改 `marketplace.json`（除非是新插件）。

### Q: 多个 Skill 可以共用一个插件吗？

可以。一个插件的 `skills/` 目录下可以有多个 Skill 子目录：

```
plugins/<插件名>/skills/
├── skill-a/
│   ├── SKILL.md
│   └── agents/openai.yaml
└── skill-b/
    ├── SKILL.md
    └── agents/openai.yaml
```