package com.checkz.aicodehelper.ai;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;

import java.util.List;

/**
 * @InterfaceName AiCodeHelperService
 * @Description AI Service
 * @Author zhaofengwang
 * @Date 2025/12/3 1:50
 * @Version 1.0
 **/
//注解代替工厂模式，选择其一否则会冲突；但使用此方式会降低灵活性，不建议使用此方式
//@AiService(chatMemory = "xxx")
public interface AiCodeHelperService {

    //读取配置文件设置提示词
    @SystemMessage(fromResource = "system-prompt.txt")
    String chat(String userMessage);

    //会话隔离，区分不同用户
//    String chat(@MemoryId int memoryId, String userMessage);

    //结构化输出，方便持久化
    @SystemMessage(fromResource = "system-prompt.txt")
    StudyReport chatForStudyReport(String userMessage);
    //学习建议报告
    record StudyReport(String userName, List<String> suggestions){};

    //返回封装后的回答结果
    @SystemMessage(fromResource = "system-prompt.txt")
    Result<String> suggestWithRag(String userMessage);
}
