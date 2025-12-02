package com.checkz.aicodehelper.ai;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @ClassName AiCodeHelperServiceFactory
 * @Description TODO
 * @Author zhaofengwang
 * @Date 2025/12/3 1:55
 **/
//当使用@AiService注解时不可以使用工厂模式
@Configuration
public class AiCodeHelperServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;

    @Bean
    public AiCodeHelperService aiCodeHelperService() {
        //会话记忆，设置最大历史记录条数
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        //使用建造者模式构造AiService
        AiCodeHelperService aiCodeHelperService = AiServices.builder(AiCodeHelperService.class)
                .chatModel(qwenChatModel)
                .chatMemory(chatMemory) //会话记忆
                //使用用户隔离时不同用户设置历史记录
                //.chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(contentRetriever)//RAG内容检索增强问答生成结果
                .build();
        return aiCodeHelperService;
    }
}
