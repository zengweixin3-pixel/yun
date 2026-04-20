package com.yupi.yupicturebacked.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yupi.yupicturebacked.model.dto.space.SpaceAddRequest;
import com.yupi.yupicturebacked.model.dto.space.SpaceQueryRequest;
import com.yupi.yupicturebacked.model.entity.Space;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yupi.yupicturebacked.model.vo.SpaceVO;
import com.yupi.yupicturebacked.model.entity.User;


import javax.servlet.http.HttpServletRequest;

/**
 * @author 29621
 * @description 针对表【space(空间)】的数据库操作Service
 * @createDate 2026-01-30 10:04:57
 */
public interface

SpaceService extends IService<Space> {
    /**
     * 获取空间VO分页
     *
     * @param spacePage 空间分页
     * @param request   请求
     * @return 空间VO分页
     */
    Page<SpaceVO> getSpaceVOPage(Page<Space> spacePage, HttpServletRequest request);

    /**
     * 校验空间是否合法
     *
     * @param space 空间
     * @param add   是否为创建校验
     */
    void validSpace(Space space, boolean add);

    SpaceVO getSpaceVO(Space space, HttpServletRequest request);

    /**
     * 获取查询包装器
     *
     * @param spaceQueryRequest 空间查询请求
     * @return 查询包装器
     */
    QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);

    /**
     * 根据空间级别填充文件空间
     *
     * @param space 空间
     */
    void fillSpaceBySpaceLevel(Space space);

    /**
     * 添加空间
     *
     * @param spaceAddRequest 空间添加请求
     * @param loginUser       登录用户
     * @return 空间 id
     */
    long addSpace(SpaceAddRequest spaceAddRequest, User loginUser);


    /**
     * 校验空间是否有操作权限
     *
     * @param space     空间
     * @param loginUser 登录用户
     */
    void checkSpaceAuth(Space space, User loginUser);
}
