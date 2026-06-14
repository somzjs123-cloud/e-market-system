package com.emarket.service.impl;

import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.jwt.JWTUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.emarket.dto.LoginRequest;
import com.emarket.dto.LoginResponse;
import com.emarket.entity.User;
import com.emarket.exception.BusinessException;
import com.emarket.mapper.UserMapper;
import com.emarket.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户服务实现类
 *
 * 核心功能:
 *   login()    — 密码使用 MD5 加密后与数据库比对, 成功后签发 JWT Token
 *   register() — 校验用户名唯一性, 密码 MD5 加密后存储
 *   getById()  — 查询用户信息
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    /** JWT 签名密钥 */
    @Value("${jwt.secret}")
    private String jwtSecret;

    /** JWT 过期时间 (毫秒), 默认 86400000 (24小时) */
    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * 用户登录
     *
     * 流程:
     *   1. 根据用户名查询用户
     *   2. 对输入的明文密码做 MD5 加密
     *   3. 与数据库密文比对 (密码错误和用户不存在返回相同的模糊提示)
     *   4. 比对通过后生成 JWT Token (payload 包含 userId 和 username)
     *   5. 返回 LoginResponse (token + 用户基本信息)
     *
     * @param request 包含 username 和 password 的登录请求
     * @return 登录成功响应
     * @throws BusinessException 用户名或密码错误
     */
    @Override
    public LoginResponse login(LoginRequest request) {
        // 1. 根据用户名查询
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, request.getUsername());
        User user = userMapper.selectOne(wrapper);

        if (user == null) {
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 2. MD5 加密后比对 (安全考量: 统一模糊提示, 不暴露是用户名不存在还是密码错误)
        String encryptedPassword = DigestUtil.md5Hex(request.getPassword());
        if (!user.getPassword().equals(encryptedPassword)) {
            throw new BusinessException(400, "用户名或密码错误");
        }

        // 3. 生成 JWT Token (payload 携带 userId 和 username)
        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", user.getId());
        payload.put("username", user.getUsername());

        String token = JWTUtil.createToken(payload,
                jwtSecret.getBytes(StandardCharsets.UTF_8));

        // 4. 返回登录响应
        return new LoginResponse(token, user.getId(), user.getUsername(), user.getNickname());
    }

    /**
     * 用户注册
     *
     * 流程:
     *   1. 校验用户名是否已存在
     *   2. 对明文密码进行 MD5 加密
     *   3. 保存用户信息
     *
     * @param user 包含用户名和明文密码的用户对象
     * @return 保存后的用户对象
     * @throws BusinessException 用户名已存在
     */
    @Override
    public User register(User user) {
        // 检查用户名唯一性
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        if (userMapper.selectOne(wrapper) != null) {
            throw new BusinessException(400, "用户名已存在");
        }
        // MD5 加密密码后保存
        user.setPassword(DigestUtil.md5Hex(user.getPassword()));
        userMapper.insert(user);
        return user;
    }

    /**
     * 根据ID查询用户信息
     *
     * @param id 用户ID
     * @return 用户对象
     * @throws BusinessException 用户不存在
     */
    @Override
    public User getById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        return user;
    }
}
