package com.hupi.hupiaiagent.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

@SpringBootTest
class devOpsAppTest {

    @Resource
    private DevOpsApp devOpsApp;

    @Test
    void testChat() {
        String chatId = UUID.randomUUID().toString();
        // 第一轮
        String message = "我的 Linux 服务器 ssh 连不上了，怎么回事？";
        String answer = devOpsApp.doChat(message, chatId);
        // 第二轮
        message = "用 xshell 连的，提示‘Connection refused’，服务器是 CentOS 7 系统。";
        answer = devOpsApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
        // 第三轮
        message = "昨天还能连，今天早上突然不行，没动过防火墙，ssh 服务没手动关过。";
        answer = devOpsApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();
        String message = "我是张三。我的 Linux 服务器 ssh 连不上了，用 xshell 连的，提示‘Connection refused’，服务器是 CentOS 7 系统。昨天还能连，今天早上突然不行，没动过防火墙，ssh 服务没手动关过，你可以给我提供解决方案吗？";
        DevOpsApp.DevOpsReport devOpsReport = devOpsApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(devOpsReport);
    }

    @Test
    void doChatWithRag() {
        String chatId = UUID.randomUUID().toString();
        String message = "Linux 服务器 ssh 连不上了，昨天还能连，今天早上突然不行，没动过防火墙，ssh 服务没手动关过,怎么办？";
        String answer = devOpsApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(answer);
    }

//    @Test
    void doChatWithTools() {
        // 测试联网搜索问题的答案(需要配置search-api才可正常运行)
//        testMessage("我的 Linux 服务器 ssh 连不上了，怎么回事？");

        // 测试网页抓取：恋爱案例分析(需要配置search-api才可正常运行)
        testMessage("该网站（https://baike.baidu.com/item/%E8%BF%90%E7%BB%B4/8253097）写了些啥？");

        // 测试资源下载：图片下载(需要配置search-api才可正常运行)
        testMessage("直接下载一张适合做运维工程师的图片为文件");

        // 测试终端操作：执行代码(需要先写脚本)
        testMessage("执行 Python3 脚本来生成数据分析报告");

        // 测试文件操作：保存用户档案
        testMessage("保存运维工作报告为文件");

        // 测试 PDF 生成
        testMessage("生成一份‘运维工程师基本介绍’的PDF");
    }

    private void testMessage(String message) {
        String chatId = UUID.randomUUID().toString();
        String answer = devOpsApp.doChatWithTools(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithMcp() {
        String chatId = UUID.randomUUID().toString();
        // 测试地图 MCP
//        String message = "我有工单要去到中国电信天河电信分局工业园机楼，请为我规划路线";
//        String answer =  devOpsApp.doChatWithMcp(message, chatId);
//        Assertions.assertNotNull(answer);
        // 测试图片搜索 MCP
        String message = "帮我搜索一些交换机的图片";
        String answer =  devOpsApp.doChatWithMcp(message, chatId);
        Assertions.assertNotNull(answer);
    }
}
