# dsh-crauto-demo

用于验证 `dsh-cr-watch` 自动代码评审的 Java 示例项目（内存版订单服务）。
代码刻意保留了几处典型问题，用来观察评审结果，不是可直接上线的实现。

## 结构

```
src/main/java/com/example/
  Main.java           入口：示例数据 + 输出
  Order.java          订单
  OrderStatus.java    订单状态
  OrderService.java   订单服务（内存实现）
```

## 构建 / 运行

需要 JDK 17+ 和 Maven：

```bash
mvn -q package
java -cp target/dsh-crauto-demo-1.0.0.jar com.example.Main
```

没有 Maven 时也可以直接编译：

```bash
javac -d out src/main/java/com/example/*.java
java -cp out com.example.Main
```

## 说明

- 金额用 `double`，只是示例；生产环境应使用 `BigDecimal`。
- 没有持久化、没有并发控制，仅用于演示代码评审。
