package com.zhanyan.heiaicode.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.zhanyan.heiaicode.model.dto.app.AppQueryRequest;
import com.zhanyan.heiaicode.model.vo.AppVO;
import com.zhanyan.heiaicode.model.entity.App;
import com.zhanyan.heiaicode.model.entity.User;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 *  服务层。
 *
 * @author zhanyan
 */
public interface AppService extends IService<App> {

    /**
     * 获取查询结果封装
     *
     * @param app
     * @return
     */
    AppVO getAppVO(App app);

    /**
     * 获取查询条件
     *
     * @param appQueryRequest
     * @return
     */
    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    /**
     * 获取查询结果封装列表
     *
     * @param appList
     * @return
     */
    List<AppVO> getAppVOList(List<App> appList);

    /**
     * 聊天生成代码
     *
     * @param userMessage
     * @param user
     * @param appId
     * @return
     */
    Flux<String> chatToGenCode(Long appId, String userMessage, User user);

    /**
     * 应用部署
     * @param appId 应用ID
     * @param user 登录用户
     * @return
     */
    String deployApp(Long appId, User user);
}
