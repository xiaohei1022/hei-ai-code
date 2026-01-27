package com.zhanyan.heiaicode.controller;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.zhanyan.heiaicode.annotation.AuthCheck;
import com.zhanyan.heiaicode.common.BaseResponse;
import com.zhanyan.heiaicode.common.ResultUtils;
import com.zhanyan.heiaicode.constant.UserConstant;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.exception.ThrowUtils;
import com.zhanyan.heiaicode.model.dto.chathistory.ChatHistoryQueryRequest;
import com.zhanyan.heiaicode.model.entity.User;
import com.zhanyan.heiaicode.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import com.zhanyan.heiaicode.model.entity.ChatHistory;
import com.zhanyan.heiaicode.service.ChatHistoryService;

import java.time.LocalDateTime;

/**
 *  控制层。
 *
 * @author zhanyan
 */
@RestController
@RequestMapping("/chatHistory")
public class ChatHistoryController {

    @Resource
    private ChatHistoryService chatHistoryService;

    @Resource
    private UserService userService;

    /**
     * 分页查询某个应用的对话历史（游标查询）。
     *
     * @param page 分页对象
     * @return 分页对象
     */
    @GetMapping("/app/{appId}")
    public BaseResponse<Page<ChatHistory>> listAppChatHistory(@PathVariable Long appId,
                                               @RequestParam(defaultValue = "10") int pageSize,
                                               @RequestParam(required = false) LocalDateTime lastCreateTime,
                                               HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        Page<ChatHistory> page = chatHistoryService.listAppChatHistory(appId, pageSize, lastCreateTime, loginUser);
        return ResultUtils.success(page);
    }

    /**
     * 管理员分页查询所有对话历史
     *
     * @param chatHistoryQueryRequest 查询请求
     * @return 对话历史分页
     */
    @PostMapping("/admin/list/page/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Page<ChatHistory>> listAllChatHistoryByPageForAdmin(@RequestBody ChatHistoryQueryRequest chatHistoryQueryRequest) {
        ThrowUtils.throwIf(chatHistoryQueryRequest == null, ErrorCode.PARAMS_ERROR);
        long pageNum = chatHistoryQueryRequest.getPageNum();
        long pageSize = chatHistoryQueryRequest.getPageSize();
        // 查询数据
        QueryWrapper queryWrapper = chatHistoryService.getQueryWrapper(chatHistoryQueryRequest);
        Page<ChatHistory> result = chatHistoryService.page(Page.of(pageNum, pageSize), queryWrapper);
        return ResultUtils.success(result);
    }
}
