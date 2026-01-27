package com.zhanyan.heiaicode.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.zhanyan.heiaicode.model.dto.chathistory.ChatHistoryQueryRequest;
import com.zhanyan.heiaicode.model.entity.ChatHistory;
import com.zhanyan.heiaicode.model.entity.User;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;

import java.time.LocalDateTime;

/**
 * 服务层。
 *
 * @author zhanyan
 */
public interface ChatHistoryService extends IService<ChatHistory> {

    /**
     * 保存聊天记录
     *
     * @param appId       应用id
     * @param userId      创建用户id
     * @param message     消息
     * @param messageType 消息类型
     * @return 是否保存成功
     */
    boolean saveChatHistory(Long appId, Long userId, String message, String messageType);

    /**
     * 删除应用对话记录
     * @param appId
     * @return
     */
    boolean deleteByAppId(Long appId);

    /**
     * 加载应用对话记录到内存
     * @param appId
     * @param chatMemory
     * @param maxCount
     * @return
     */
    int loadChatHistoryToMemory(Long appId, MessageWindowChatMemory chatMemory, int maxCount);

    /**
     * 获取查询包装类
     *
     * @param chatHistoryQueryRequest
     * @return
     */
    QueryWrapper getQueryWrapper(ChatHistoryQueryRequest chatHistoryQueryRequest);

    /**
     * 获取应用对话记录
     * @param appId
     * @param pageSize
     * @param lastCreateTime
     * @return
     */
    Page<ChatHistory> listAppChatHistory(Long appId, int pageSize, LocalDateTime lastCreateTime, User loginUser);
}
