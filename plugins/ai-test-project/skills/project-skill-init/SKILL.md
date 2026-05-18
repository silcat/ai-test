# 项目团队 Skill 初始化

当用户要求在项目中创建新的团队 Skill、初始化项目 Skill 体系、或为项目添加内置 Skill 时，使用本 Skill。

## 触发条件

- 用户说"创建项目 Skill"、"初始化项目 Skill"、"添加团队 Skill"、"项目内置 Skill"
- 用户提到需要在项目中新增一个可共享给团队的能力

## 目标目录结构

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
```

## 执行步骤

### Step 1: 确认或创建 marketplace.json

路径：`.agents/plugins/marketplace.json`

若文件不存在，创建：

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

若文件已存在，在 `plugins` 数组中追加新的插件条目。

| 字段 | 说明 |
|------|------|
| `plugins[].name` | 插件唯一标识，与 `plugins/<插件名>` 目录名一致 |
| `plugins[].source.path` | 相对于项目根目录 |
| `plugins[].policy.installation` | 必须为 `"INSTALLED_BY_DEFAULT"` |

### Step 2: 创建 plugin.json

路径：`plugins/<插件名>/.codex-plugin/plugin.json`

```json
{
  "name": "<插件名>",
  "version": "1.0.0",
  "description": "<一句话描述>",
  "skills": "./skills/"
}
```

### Step 3: 编写 SKILL.md

路径：`plugins/<插件名>/skills/<skill名>/SKILL.md`

SKILL.md 必须包含：
- Skill 用途说明
- 触发条件（何时应使用）
- 完整的执行流程或规则
- 必要的模板（代码、配置等）
- 检查清单

命名规则：英文小写 + 连字符，如 `maven-template`、`project-skill-init`。

### Step 4: 创建 openai.yaml

路径：`plugins/<插件名>/skills/<skill名>/agents/openai.yaml`

```yaml
name: <skill名>
description: <一句话描述>
tools: "*"
model: gpt-5.2
```

### Step 5: Git 提交

```bash
git add .agents/ plugins/
git commit -m "feat: 添加项目团队 Skill：<skill名>"
```

团队成员 clone/pull 后用 IDE 打开项目，Skill 自动可用。

## 验证检查清单

- [ ] `.agents/plugins/marketplace.json` 存在且格式正确
- [ ] `plugins/<插件名>/.codex-plugin/plugin.json` 存在，`skills` 指向 `./skills/`
- [ ] `plugins/<插件名>/skills/<skill名>/SKILL.md` 存在，内容完整
- [ ] `plugins/<插件名>/skills/<skill名>/agents/openai.yaml` 存在
- [ ] `marketplace.json` 中 `installation` 为 `"INSTALLED_BY_DEFAULT"`
- [ ] `plugin.json` 中 `name` 与插件目录名一致
- [ ] 已 `git commit`

## 注意事项

- **AGENTS.md vs Skill**：项目规则/约定放 AGENTS.md，领域知识/流程放 Plugin + Skill。不按位置分工，按职责分工。
- **多 Skill 共用一个插件**：在 `skills/` 下创建多个子目录即可，无需新建插件。
- **新增 Skill 到已有插件**：直接在 `skills/` 下新建目录，无需改 `marketplace.json`。