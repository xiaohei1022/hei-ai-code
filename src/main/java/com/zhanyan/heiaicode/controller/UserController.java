package com.zhanyan.heiaicode.controller;

import com.mybatisflex.core.paginate.Page;
import com.zhanyan.heiaicode.annotation.AuthCheck;
import com.zhanyan.heiaicode.common.BaseResponse;
import com.zhanyan.heiaicode.common.DeleteRequest;
import com.zhanyan.heiaicode.common.ResultUtils;
import com.zhanyan.heiaicode.constant.UserConstant;
import com.zhanyan.heiaicode.exception.BusinessException;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.exception.ThrowUtils;
import com.zhanyan.heiaicode.model.dto.user.*;
import com.zhanyan.heiaicode.model.vo.LoginUserVO;
import com.zhanyan.heiaicode.model.vo.UserVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.zhanyan.heiaicode.model.entity.User;
import com.zhanyan.heiaicode.service.UserService;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 *  控制层。
 *
 * @author zhanyan
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    /**
     * 注册用户。
     *
     * @param userRegisterRequest 创建用户请求
     * @return 创建的用户
     */
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR);
        return ResultUtils.success(userService.userRegister(userRegisterRequest));
    }

    /**
     * 登录。
     *
     * @param userLoginRequest 登录信息
     * @param request 请求
     * @return 登录用户
     */
    @PostMapping("/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(userLoginRequest == null, ErrorCode.PARAMS_ERROR);
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        return ResultUtils.success(userService.userLogin(userAccount, userPassword, request));
    }

    /**
     * 获取登录用户信息
     */
    @GetMapping("/get/login")
    public BaseResponse<LoginUserVO> getLoginUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return ResultUtils.success(userService.getLoginUserVO(loginUser));
    }

    /**
     * 登出。
     *
     * @param request 登出请求
     * @return 登出结果
     */
    @PostMapping("/logout")
    public BaseResponse<Boolean> userLogout(HttpServletRequest request) {
        return ResultUtils.success(userService.userLogout(request));
    }

    /**
     * 保存。
     *
     * @param userAddRequest
     * @return {@code true} 保存成功，{@code false} 保存失败
     */
    @PostMapping("/add")
    public BaseResponse<Long> save(@RequestBody UserAddRequest userAddRequest) {
        ThrowUtils.throwIf(userAddRequest == null, ErrorCode.PARAMS_ERROR);
        long id = userService.save(userAddRequest);
        return ResultUtils.success(id);
    }

    /**
     * 根据 id 获取包装类
     */
    @GetMapping("/get/vo")
    public BaseResponse<UserVO> getUserVOById(long id) {
        BaseResponse<User> response = getUserById(id);
        User user = response.getData();
        return ResultUtils.success(userService.getUserVO(user));
    }

    /**
     * 根据 id 获取用户（仅管理员）
     */
    @GetMapping("/get")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<User> getUserById(long id) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        User user = userService.getById(id);
        ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(user);
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean b = userService.removeById(deleteRequest.getId());
        return ResultUtils.success(b);
    }

    /**
     * 根据主键更新。
     *
     * @param userUpdateRequest
     * @return {@code true} 更新成功，{@code false} 更新失败
     */
    @PutMapping("/update")
    public BaseResponse<Boolean> update(@RequestBody UserUpdateRequest userUpdateRequest) {
        ThrowUtils.throwIf(userUpdateRequest == null, ErrorCode.PARAMS_ERROR);
        boolean update = userService.update(userUpdateRequest);
        return ResultUtils.success(update);
    }

    /**
     * 查询所有。
     *
     * @return 所有数据
     */
    @GetMapping("list")
    public List<UserVO> list(@RequestBody UserQueryRequest userQueryRequest) {
        return userService.queryList(userQueryRequest);
    }


    /**
     * 分页查询。
     *
     * @param userQueryRequest 分页对象
     * @return 分页对象
     */
    @PostMapping("/list/page/vo")
    public BaseResponse<Page<UserVO>> listUserVoByPage(@RequestBody UserQueryRequest userQueryRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR);
        Page<User> userPage = userService.queryPage(userQueryRequest);

        Page<UserVO> userVOPage = new Page<>(userPage.getPageNumber(), userPage.getPageSize(), userPage.getTotalRow());
        List<User> records = userPage.getRecords();
        List<UserVO> userVOList = userService.listUserVO(records);
        userVOPage.setRecords(userVOList);
        return ResultUtils.success(userVOPage);
    }
}
