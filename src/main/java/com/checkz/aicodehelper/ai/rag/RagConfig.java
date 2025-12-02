package com.checkz.aicodehelper.ai.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

import java.util.List;

/**
 * @ClassName RagConfig
 * @Description TODO
 * @Author zhaofengwang
 * @Date 2025/12/3 3:06
 **/
@Configuration
public class RagConfig {

    @Resource
    private EmbeddingModel qwenEmbeddingModel;

    //内存向量，实际开发中使用向量数据库
    @Resource
    private EmbeddingStore<TextSegment> embeddingStore;

    @Bean
    @Lazy
    public ContentRetriever contentRetriever() {
        //1.加载文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/resources/docs");
        //2.文档切割：每个文档按照段落（可使用多种切割策略）进行切割
        // 最大1000个字符（不同策略设置不同，切割按照实际情况）
        // 每次最多重叠200个字符（）
        DocumentByParagraphSplitter paragraphSplitter = new DocumentByParagraphSplitter(1000, 200);
        //3.自定义文档加载器，把文档转换成向量并保存到向量数据库中
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder().documentSplitter(paragraphSplitter)
                // 为了提高搜索质量，为每个 TextSegment 添加文档名称
                .textSegmentTransformer(textSegment -> TextSegment.from(textSegment.metadata().getString("file_name") +
                        "\n" + textSegment.text(), textSegment.metadata()))
                //使用向量模型
                .embeddingModel(qwenEmbeddingModel)
                //使用向量数据库
                .embeddingStore(embeddingStore)
                .build();
        //加载文档（真正切割文档）
        ingestor.ingest(documents);
        //4.自定义内容加载器
        ContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(qwenEmbeddingModel)
                .maxResults(5)//最多返回5个结果
                .minScore(0.7)//过滤掉小于0.7的分数结果，按照实际效果调整
                .build();

        return contentRetriever;
    }
}

