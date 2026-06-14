package com.emarket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.emarket.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口 —— Data Access Object for users 表
 *
 * 继承 BaseMapper<User>, 提供用户的 CRUD 操作
 * 用于登录校验、注册等场景
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
