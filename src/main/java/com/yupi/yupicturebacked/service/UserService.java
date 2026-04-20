package com.yupi.yupicturebacked.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yupi.yupicturebacked.model.dto.user.UserQueryRequest;
import com.yupi.yupicturebacked.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yupi.yupicturebacked.model.vo.LoginUserVO;
import com.yupi.yupicturebacked.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author 29621
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2026-01-26 10:56:36
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param userAccount   账号
     * @param userPassword  密码
     * @param checkPassword 确认密码
     * @return 新用户id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);


    /**
     * 用户登录
     *
     * @param userAccount  账号
     * @param userPassword 密码
     * @return 登录用户VO
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取加密后的密码
     *
     * @param userPassword 密码
     * @return 加密后的密码
     */
    String getEncryptPassword(String userPassword);

    /**
     * 获取登录用户
     *
     * @param request 请求
     * @return 登录用户
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 用户注销
     *
     * @param request 请求
     * @return 是否注销成功
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 获取登录用户VO
     *
     * @param user 用户
     * @return 登录用户VO
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 获取脱敏后的用户VO
     *
     * @param user 用户
     * @return 用户VO
     */
    UserVO getUserVO(User user);

    /**
     * 获取脱敏后的用户列表VO
     *
     * @param userList 用户列表
     * @return 用户VO列表
     */
    List<UserVO> getUserVOList(List<User> userList);

    /**
     * 获取查询Wrapper
     *
     * @param userQueryRequest 用户查询请求
     * @return 查询Wrapper
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);


    /**
     * 是否为管理员
     *
     * @param user 用户
     * @return 是否为管理员
     */
    boolean isAdmin(User user);


}
