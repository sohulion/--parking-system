# caifeng
最新版本：本次更新（2026-11-23）
#### 介绍
{**100%开源，无代码丢失，为行业做贡献**}

【为什么要开源】：国内停车和充电行业 乌烟瘴气，各种垃圾公司吹牛逼，本人看不下去了，本人服务过很多大型集团，银行，上市公司，这套代码累计服务过5000个以上车场，靠得住，您可以放心使用，没有版权纠纷，本作者100%原创，我只想净化环境，避免很多停车项目被垃圾公司忽哟和割韭菜。功能介绍和使用手册见底部！让我们一起干翻那些ppt公司！让他们天天聊模式，让他们天天赋能，断他们的后路，免得他们天天忽悠咱老实人！

真开源！真开源！真开源！重要的事情说三遍！不要质疑我是广告，完整商业级代码，中国人不骗中国人，让某些假开源的同行看看，什么叫真开源！

动动您发财的小手，给点星星和fork，让老衲有更大的动力去更新迭代

#### 软件架构
springboot2 + dubbo2.7.3, 数据库是mysql，你跑100个车场没问题，这套代码最高峰时期流水每天300多万人民币都没啥问题。
说点遗憾吧！由于忙于其它事情了，没有时间迭代，原来为了追求功能丰富，使用了大量联表，导致没法处理几百亿那种数据体量，不过根据我的经验，已经满足国内99%停车项目需求了，很多公司没有机会撑爆当前这个系统的。
兼容 臻识/华夏/芊熠/海康/大华  其它相机你们自己接入即可，很简单。网络协议支持：mqtt协议，tcp协议，http协议，websocket协议

![cf-parking-architecture-hd.png](https://www.cfeng.wang/cf-parking-architecture-hd.png)

![cf-parking-deployment-topology-hd.png](https://www.cfeng.wang/cf-parking-deployment-topology-hd.png)

#### 安装教程

1.  安装jdk1.8
2.  安装maven
3.  安装zookeeper
4.  安装mysql8.0
5.  安装nginx1.20
6.  安装redis

#### 使用说明

1.  建议使用 IntelliJ IDEA
2.  前端代码 有 后台pc，岗亭端web，小程序
3.  

#### 参与贡献

1.  如果你想参与本项目贡献，目前仅限行业公司参
2.  如果您有好的建议，请留下issu
3.  本人能力有限，有不足的地方，各位大佬多多谅解
4.  不接受任何技术支持，代码已经100%开源，中国人不骗中国人，真开源，不是挂羊头卖狗肉的那种广告开源！


#### 注意事项
1.  本代码旨在学习交流，不承担任何风险，代码没有私包和后门，望知晓
2.  关于交流问题，本人不接受任何赞助，您不需要打赏，本人孤傲
3.  QQ交流群：824498415  为了屏蔽垃圾广告，低于一个太阳号的，拒绝入群，望您理解和海涵
4.  本项目是企业级源代码，非玩具，说缺这缺那的，先练练您的java技能，嘴下饶人，感谢您的海涵
5.  功能介绍和使用手册 https://www.showdoc.com.cn/902821218399318/9026168019094280 （密码见QQ群公告，避免有些搞破坏的恶意刷我们流量，感谢支持）
6.  动动您发财的小手，给点星星和fork，让老衲有更大的动力去更新迭代

---

#### 本次更新（2026-11-23）

本次对项目进行了整体技术栈升级与持久层改造，已通过 `mvn package -DskipTests` 全量编译打包验证。

**1. 技术栈升级**

| 组件 | 原版本 | 新版本 |
| --- | --- | --- |
| JDK | 1.8 | 17 |
| Spring Boot | 2.1.1 | 3.3.13 |
| Spring Framework | 5.1.3 | 6.1.x |
| Dubbo | 2.7.3 | 3.2.15 |
| MyBatis | 3.4.5 | 3.5.19 |
| MyBatis-Plus | 无 | 3.5.7 |
| PageHelper | 5.1.8 | 6.1.1 |
| MySQL 驱动 | mysql-connector-java 8.0.11 | mysql-connector-j 8.3.0 |
| Druid | 1.1.x | 1.2.23 |
| Swagger | Springfox 2.7.0 | Springdoc 2.6.0 |
| Lombok | 1.16.16 | 1.18.34 |

- 已完成 `javax.*` → `jakarta.*` 全量迁移（Servlet、Validation、Annotation）。
- Spring Security 升级至 6.x，资源服务器改为 `SecurityFilterChain` + `NimbusJwtDecoder`，保留原 `/oauth/token` 接口协议，新增基于 Nimbus 的 JWT 签发与校验实现。
- Dubbo 注解升级为 `@DubboService` / `@DubboReference`，各启动类补充 `@EnableDubbo`；Zookeeper 依赖切换为 `dubbo-dependencies-zookeeper-curator5`。
- 移除已废弃的 Spring Cloud OAuth2、Springfox、`spring-security-jwt` 等依赖。

**2. XML SQL 迁移到 MyBatis-Plus**

- 90 个 Mapper 全部改为 `extends BaseMapper<T>`，标准 CRUD 统一使用 MyBatis-Plus。
- 151 条自定义 SQL 全部迁移为 `@Select` / `@Insert` / `@Update` / `@Delete` 注解，动态 SQL 使用 `<script>`。
- 全部 Service 层的 Example/Criteria 查询重写为 `QueryWrapper`，共调整 600 余处查询条件与 60 余处排序。
- 删除 92 个 `*Example.java` 与 49 个 Mapper XML。
- 剩余 39 个 Mapper XML 仅保留 `resultMap` 定义（不含任何 SQL），用于承载注解无法等价表达的嵌套关联映射。

**3. 注意事项**

- 运行环境需使用 **JDK 17**，并保持 MySQL、Redis、Zookeeper 可用。
- 建议重点回归登录、短信登录、刷新令牌、设备/订单联表查询等业务。
- MyBatis-Plus 的 `updateById` 默认忽略 null 字段，原 `updateByPrimaryKey` 全量更新语义存在细微差异，涉及清空字段的场景请使用 `UpdateWrapper` 显式处理。
- 第三方设备/支付 SDK（大华、海康、支付宝、腾讯云等）保持兼容版本，未做破坏性升级。

