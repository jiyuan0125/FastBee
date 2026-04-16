# 开发环境

## Maven

| 版本 | 路径 |
|------|------|
| Apache Maven 3.9.14 | `C:\Users\Baru\Opt\apache-maven-3.9.14` |

使用前需设置 `JAVA_HOME` 和 `PATH`：

```powershell
$env:JAVA_HOME = "C:\Users\Baru\Opt\jdk-8"
$env:PATH = "C:\Users\Baru\Opt\apache-maven-3.9.14\bin;$env:PATH"
```

## JDK 环境

本项目使用 **JDK 8**，编译前必须设置 JAVA_HOME：

```powershell
$env:JAVA_HOME = "C:\Users\Baru\Opt\jdk-8"
```

| 版本 | 路径 | JAVA_HOME |
|------|------|-----------|
| JDK 8 (1.8.0_482) | `~/Opt/jdk-8` | `C:\Users\Baru\Opt\jdk-8` |
| JDK 17 (17.0.18) | `~/Opt/jdk-17` | `C:\Users\Baru\Opt\jdk-17` |
| JDK 21 (21.0.10 LTS) | `~/Opt/jdk-21` | `C:\Users\Baru\Opt\jdk-21` |

## 编译命令

```powershell
$env:JAVA_HOME = "C:\Users\Baru\Opt\jdk-8"
$env:PATH = "C:\Users\Baru\Opt\apache-maven-3.9.14\bin;$env:PATH"
# 在 springboot/ 目录下执行
mvn compile
```
