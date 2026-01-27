package com.zhanyan.heiaicode.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.zhanyan.heiaicode.model.dto.user.UserAddRequest;
import com.zhanyan.heiaicode.model.dto.user.UserQueryRequest;
import com.zhanyan.heiaicode.model.dto.user.UserRegisterRequest;
import com.zhanyan.heiaicode.model.dto.user.UserUpdateRequest;
import com.zhanyan.heiaicode.model.entity.User;
import com.zhanyan.heiaicode.model.vo.LoginUserVO;
import com.zhanyan.heiaicode.model.vo.UserVO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

/**
 *  服务层。
 *
 * @author zhanyan
 */
public interface UserService extends IService<User> {

    /**
     *  用户注册
     * @param userRegisterRequest
     * @return
     */
    long userRegister(UserRegisterRequest userRegisterRequest);

    /**
     *  用户登录
     * @param userAccount
     * @param userPassword
     * @param request
     * @return
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 获取脱敏用户
     *
     * @param loginUser
     */
    LoginUserVO getLoginUserVO(User loginUser);

    /**
     * 退出登录
     *
     * @param request
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 新增用户信息
     */
    long save(UserAddRequest userAddRequest);

    /**
     * 根据主键删除
     */
    boolean remove(Long id);

    /**
     * 根据主键更新
     */
    boolean update(UserUpdateRequest userUpdateRequest);

    /**
     * 查询所有(分页)
     */
    Page<User> queryPage(UserQueryRequest userQueryRequest);

    /**
     * 获取脱密信息列表
     */
    List<UserVO> listUserVO(List<User> userList);

    /**
     * 获取脱密信息
     */
    UserVO getUserVO(User user);

    /**
     * 获取用户信息列表
     */
    List<UserVO> queryList(UserQueryRequest userQueryRequest);
}
