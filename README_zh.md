中文 | [English](README.md)
# 📚 ZenRead: Java 媒体库管理项目

这是一个基于 **Java 17** 开发的个人项目，用于高效管理书籍与有声书资源 📖🎧。

该项目是我在完成大一课程之余，为了深入探究 **面向对象编程 (OOP)** 与 **函数式编程 (FP)**（如 Java Streams）结合使用而设计的实践项目。

## 🌱 技术要点与实践心得

* **高级 OOP 实践：** 利用 Java 17 的特性构建了严谨的 `MediaItem` 类层次结构；通过 `private final` 字段和严格的构造函数校验确保封装性与不可变性。
* **Stream API 与 泛型：** 舍弃了传统的循环逻辑，改用声明式的 `.stream()` 流处理进行过滤、分组和聚合运算。实现了如 `filterByType(Class<T>)` 等泛型方法以提升代码复用率。
* **防御式编程：** 全面引入 `Optional` 类以消除 `NullPointerException` 风险；通过返回不可变列表 (`.toList()`) 确保数据安全；自定义了受检异常（如 `MediaNotFoundException`）进行错误处理。

## ▶️ 快速开始
1.  确保本地已安装 **JDK 17** 或更高版本。
2.  使用 IntelliJ IDEA 或其他 IDE 打开项目。
3.  运行 `Main.java` 即可查看媒体库引擎的运行效果。

## 🧪 单元测试
项目包含基于 **JUnit 5** 的测试用例，用于验证 `MediaLibrary` 的核心逻辑（例如：确保查重机制正常运行）。你可以直接运行 `tests/` 目录下的测试脚本。

## 💻 运行示例
`Library size: 5 items
--- Top Rated ---
[Novel] Circe by Madeline Miller | Fantasy | ★ 4.9 | 393 pages`

## 🤔 开发初衷
作为一名计算机科学系大一学生，我希望通过此项目：
* 在课程作业之外，练习编写整洁（Clean Code）、高可读性的 Java 代码。
* 熟练掌握 Java Streams API 的各种高级操作。
* 理解在实际开发中，OOP 的严谨性与 FP 的简洁性是如何相辅相成的。

## 🚀 未来规划
* **持久化存储：** 计划引入 JSON 文件存取或轻量级数据库支持。
* **交互式 CLI：** 开发一个简单的命令行界面，方便用户交互。
* **后端扩展：** 未来考虑将其重构为基于 Spring Boot 的微服务。

## 🗂️ 项目结构

```text
📦 ZenRead
┣ 📂 src                    # 源代码
┃ ┣ 📂 main                 # 主程序逻辑 (核心实体类与库管理)
┃ ┗ 📂 test                 # 单元测试与测试资源 (JUnit 5)
┣ 📂 docs                   # 项目相关文档
┣ 📂 assets                 # 静态资源 (图片、演示图等)
┣ 📜 README.md              # 英文说明文档
┣ 📜 README_zh.md           # 中文说明文档
┣ 📜 pom.xml                # Maven 依赖配置 (或 build.gradle)
┗ 📜 .gitignore             # Git 忽略配置文件