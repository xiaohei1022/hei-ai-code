package com.zhanyan.heiaicode.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zhanyan.heiaicode.exception.BusinessException;
import com.zhanyan.heiaicode.exception.ErrorCode;
import com.zhanyan.heiaicode.model.dto.user.UserAddRequest;
import com.zhanyan.heiaicode.model.dto.user.UserQueryRequest;
import com.zhanyan.heiaicode.model.dto.user.UserRegisterRequest;
import com.zhanyan.heiaicode.model.dto.user.UserUpdateRequest;
import com.zhanyan.heiaicode.model.entity.User;
import com.zhanyan.heiaicode.mapper.UserMapper;
import com.zhanyan.heiaicode.model.enums.UserRoleEnum;
import com.zhanyan.heiaicode.model.vo.LoginUserVO;
import com.zhanyan.heiaicode.model.vo.UserVO;
import com.zhanyan.heiaicode.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.zhanyan.heiaicode.constant.UserConstant.USER_LOGIN_STATE;

/**
 *  服务层实现。
 *
 * @author zhanyan
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>  implements UserService{

    private static final String SALT = "heiaicode";

    @Override
    public long userRegister(UserRegisterRequest userRegisterRequest) {
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        // 1、校验参数是否为空
        if (StrUtil.hasBlank(userAccount, userPassword, checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }

        // 2、校验参数长度
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户账号过短");
        }
        if (userPassword.length() < 8 || checkPassword.length() < 8) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户密码过短");
        }
        if (!userPassword.equals(checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "两次输入的密码不一致");
        }

        // 3、校验用户名是否已存在
        QueryWrapper queryWrapper = QueryWrapper.create();
        queryWrapper.eq("userAccount", userAccount);
        long i = this.mapper.selectCountByQuery(queryWrapper);
        if (i > 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户已存在");
        }

        // 4、密码加密
        String encryptPassword = getEncryptPassword(userPassword);

        // 5、插入数据
        User user = new User();
        user.setUserAccount(userAccount);
        user.setUserPassword(encryptPassword);
        user.setUserRole(UserRoleEnum.USER.getValue());
        user.setUserName("无名");
        boolean saveResult = this.save(user);
        if (!saveResult) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "注册失败");
        }
        return user.getId();
    }

    @Override
    public LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request) {
        // 1、校验参数是否为空
        if (StrUtil.hasBlank(userAccount, userPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }

        // 2、校验参数长度
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户账号过短");
        }
        if (userPassword.length() < 8) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户密码过短");
        }

        // 3、校验用户是否存在
        String encryptPassword = getEncryptPassword(userPassword);
        QueryWrapper queryWrapper = QueryWrapper.create();
        queryWrapper.eq("userAccount", userAccount);
        queryWrapper.eq("userPassword", encryptPassword);
        User user = this.mapper.selectOneByQuery(queryWrapper);
        if (user == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号或者密码错误");
        }

        // 4、保存用户登录态
        request.getSession().setAttribute(USER_LOGIN_STATE, user);

        // 5、脱敏返回用户信息
        return this.getLoginUserVO(user);
    }

    @Override
    public User getLoginUser(HttpServletRequest request) {
        User currentUser = (User) request.getSession().getAttribute(USER_LOGIN_STATE);
        if (currentUser == null || currentUser.getId() == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }

        // 获取最新的用户信息
        long userId = currentUser.getId();
        currentUser = this.mapper.selectOneById(userId);
        if (currentUser == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        return currentUser;
    }

    /**
     * 获取加密密码
     * @param userPassword
     * @return
     */
    public String getEncryptPassword(String userPassword) {
        return DigestUtils.md5DigestAsHex((SALT + userPassword).getBytes());
    }

    /**
     * 获取脱敏用户信息
     * @param user
     * @return
     */
    @Override
    public LoginUserVO getLoginUserVO(User user) {
        if (user == null) {
            return null;
        }
        LoginUserVO loginUserVO = new LoginUserVO();
        BeanUtil.copyProperties(user, loginUserVO);
        return loginUserVO;
    }

    @Override
    public boolean userLogout(HttpServletRequest request) {
        Object attribute = request.getSession().getAttribute(USER_LOGIN_STATE);
        if (attribute == null) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "未登录");
        }

        // 移除登录态
        request.getSession().removeAttribute(USER_LOGIN_STATE);
        return true;
    }

    @Override
    public long save(UserAddRequest userAddRequest) {
        String userAccount = userAddRequest.getUserAccount();
        // 1、校验参数是否为空
        if (StrUtil.hasBlank(userAccount)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }

        // 2、校验参数长度
        if (userAccount.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户账号过短");
        }

        User user = new User();
        BeanUtil.copyProperties(userAddRequest, user);
        // 设置默认密码：12345678
        String encryptPassword = this.getEncryptPassword("12345678");
        user.setUserPassword(encryptPassword);
        boolean save = this.save(user);
        if (!save){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "保存失败");
        }
        return user.getId();
    }

    @Override
    public boolean remove(Long id) {
        if (id == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数为空");
        }
        return this.removeById(id);
    }

    @Override
    public boolean update(UserUpdateRequest userUpdateRequest) {
        // 判断是否存在
        Long id = userUpdateRequest.getId();
        User user = this.mapper.selectOneById(id);
        if (user == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户不存在");
        }
        BeanUtil.copyProperties(userUpdateRequest, user);
        return this.updateById(user);
    }

    @Override
    public Page<User> queryPage(UserQueryRequest userQueryRequest) {
        QueryWrapper queryWrapper = this.getQueryWrapper(userQueryRequest);
        return this.page(Page.of(userQueryRequest.getPageNum(), userQueryRequest.getPageSize()), queryWrapper);
    }

    @Override
    public UserVO getUserVO(User user) {
        if (user == null) {
            return null;
        }
        UserVO userVO = new UserVO();
        BeanUtil.copyProperties(user, userVO);
        return userVO;
    }

    @Override
    public List<UserVO> queryList(UserQueryRequest userQueryRequest) {
        QueryWrapper queryWrapper = this.getQueryWrapper(userQueryRequest);
        List<User> userList = this.list(queryWrapper);
        return this.listUserVO(userList);
    }

    @Override
    public List<UserVO> listUserVO(List<User> userList) {
        if (CollUtil.isEmpty(userList)) {
            return new ArrayList<>();
        }
        return userList.stream().map(this::getUserVO).collect(Collectors.toList());
    }


    /**
     * 获取查询条件
     * @param userQueryRequest
     * @return
     */
    public QueryWrapper getQueryWrapper(UserQueryRequest userQueryRequest) {
        Long id = userQueryRequest.getId();
        String userAccount = userQueryRequest.getUserAccount();
        String userName = userQueryRequest.getUserName();
        String userProfile = userQueryRequest.getUserProfile();
        String userRole = userQueryRequest.getUserRole();
        String sortField = userQueryRequest.getSortField();
        String sortOrder = userQueryRequest.getSortOrder();
        return QueryWrapper.create()
                .eq("id", id)
                .like("userAccount", userAccount)
                .like("userName", userName)
                .like("userProfile", userProfile)
                .eq( "userRole", userRole)
                .orderBy(sortField, "ascend".equals(sortOrder));
    }
}
