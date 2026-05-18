 # Codex 工作区使用指南
 
 ## 一、工作区存储位置
 
 所有工作区统一存放在 `D:\编程\AI\codex工作区\`，禁止 C 盘创建。
 
 ## 二、创建项目工作区（git worktree 方案）
 
 ### 2.1 初始化项目
 
 ```powershell
 cd D:\编程\AI\codex工作区\<项目>
 git init
 git add -A
 git commit -m "init"
 ```
 
 ### 2.2 创建 main 子目录
 
 ```powershell
 mkdir main
 Move-Item * main\ -Exclude main,.git
 ```
 
 ### 2.3 创建分支 worktree
 
 ```powershell
 cd main
 git branch feature-<需求名>
 git worktree add ../feature-<需求名> feature-<需求名>
 ```
 
 ### 2.4 注册到 config.toml
 
 Agent 自动完成。
 
 ### 2.5 App 侧边栏注册
 
 Codex App → Ctrl+O → 逐个打开每个子目录一次，此后永久保留。
 
 ## 三、最终目录结构
 
 ```
 D:\编程\AI\codex工作区\<项目>\
 ├── .git\                  ← 隐藏，统一版本控制
 ├── main\                  ← main/master 分支
 ├── feature-<需求>\         ← 各功能分支
 └── fix-<问题>\             ← 修复分支
 ```
 
 IDEA 直接打开项目根目录，所有分支作为子模块可见。
 
 ## 四、删除工作区
 
 ### 4.1 删除子分支（保留 main）
 
 ```powershell
 cd D:\编程\AI\codex工作区\<项目>\main
 git worktree remove ../<分支名>
 git branch -d <分支名>
 ```
 
 main/master **不删除**。
 
 ### 4.2 App 侧边栏
 
 右键工作区 → 移除（只清 UI，不动磁盘）。
 
 ### 4.3 删除整个项目
 
 ```powershell
 Remove-Item -Recurse "D:\编程\AI\codex工作区\<项目>"
 ```
 
## 五、关联 Skill

 ### $workspace-delete
 
 位置：`C:\Users\admin\.codex\skills\workspace-delete\`
 
 触发词："删除工作区"、"移除 XX 分支"、"清理工作区"
 
 三步流程：
 1. App 侧边栏右键 → 移除（用户操作）
 2. `git worktree remove` + `git branch -d`（Agent 执行）
 3. 清理 `config.toml` 僵尸条目（Agent 自动）
 
 不删 `main`/`master` 分支。

## 六、全局规则

 位置：`C:\Users\admin\.codex\AGENTS.md`
 
 内容：
 - 工作区强制存放在 `D:\编程\AI\codex工作区\`
 - 创建流程：git init → git branch → git worktree add → 注册 config.toml
 - 命名规范：`main` / `feature-<需求>` / `fix-<问题>`
 - 所有操作自动执行，无需用户确认
