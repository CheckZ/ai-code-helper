package com.checkz.aicodehelper.ai;

import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeHelperServiceTest {

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @Test
    void chat() {
        String result = aiCodeHelperService.chat("你好，我是Java程序员CheckZ，请给我学习AI大模型的建议");
        System.out.println(result);
    }

    //测试会话记忆
    @Test
    void chatWithMemory() {
        String result = aiCodeHelperService.chat("你好，我是Java程序员CheckZ，请给我学习AI大模型的建议");
        System.out.println(result);

        System.out.println("*****以下是测试会话记忆*****");

        result = aiCodeHelperService.chat("AI技术适用于哪些项目场景呢？");
        System.out.println(result);
    }

    //测试学习建议报告
    @Test
    void chatForStudyReport() {
        String userMessage = "你好，我是Java程序员CheckZ，请给我学习AI大模型的学习建议指南";
        AiCodeHelperService.StudyReport studyReport = aiCodeHelperService.chatForStudyReport(userMessage);
        System.out.println(studyReport);
    }

    //测试基于RAG的学习建议回答
    @Test
    void chatForStudyReportWithRag() {
        String userMessage = "你好，我是Java程序员CheckZ，请给我面试需要准备的重要面试题";
        String result = aiCodeHelperService.chat(userMessage);
        System.out.println(result);
    }

    //测试基于RAG的封装结果学习建议报告
    @Test
    void suggestWithRag() {
        String userMessage = "你好，我是Java程序员CheckZ，请给我面试需要准备的常见面试题";
        Result<String> result = aiCodeHelperService.suggestWithRag(userMessage);
        System.out.println(result.sources());//RAG检索到的文档切片
        System.out.println(result.content());//获取输出结果内容
    }

    //测试Tool Calling
    @Test
    void chatWithTools() {
        String result = aiCodeHelperService.chat("有哪些常见的计算机网络面试题？");
        System.out.println(result);
    }
}