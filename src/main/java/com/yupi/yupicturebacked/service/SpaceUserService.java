package com.yupi.yupicturebacked.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yupi.yupicturebacked.model.dto.space.SpaceAddRequest;
import com.yupi.yupicturebacked.model.dto.space.SpaceQueryRequest;
import com.yupi.yupicturebacked.model.dto.spaceuser.SpaceUserAddRequest;
import com.yupi.yupicturebacked.model.dto.spaceuser.SpaceUserQueryRequest;
import com.yupi.yupicturebacked.model.entity.Space;
import com.yupi.yupicturebacked.model.entity.SpaceUser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yupi.yupicturebacked.model.entity.User;
import com.yupi.yupicturebacked.model.vo.SpaceUserVO;
import com.yupi.yupicturebacked.model.vo.SpaceVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @author 29621
 * @description 针对表【space_user(空间用户关联表)】的数据库操作Service
 * @createDate 2026-02-04 14:55:10
 */
public interface SpaceUserService extends IService<SpaceUser> {
    /**
     * 获取空间VO分页
     *
     * @param spaceUserList 获取空间成员包装类
     * @return 空间成员VO分页
     */
    List<SpaceUserVO> getSpaceUserVOList(List<SpaceUser> spaceUserList);

    /**
     * 校验空间成员是否合法
     *
     * @param spaceUser 空间成员
     * @param add       是否为创建校验
     */
    void validSpaceUser(SpaceUser spaceUser, boolean add);

    /**
     * 获取空间成员VO
     *
     * @param spaceUser 空间成员
     * @param request   请求
     * @return 空间成员VO
     */
    SpaceUserVO getSpaceUserVO(SpaceUser spaceUser, HttpServletRequest request);

    /**
     * 获取查询包装器
     *
     * @param spaceUserQueryRequest 空间成员查询请求
     * @return 查询包装器
     */
    QueryWrapper<SpaceUser> getQueryWrapper(SpaceUserQueryRequest spaceUserQueryRequest);

    /**
     * 添加空间成员
     *
     * @param spaceUserAddRequest 空间成员添加请求
     * @return 空间 id
     */
    long addSpaceUser(SpaceUserAddRequest spaceUserAddRequest);

}
