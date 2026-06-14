package com.emarket.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;

/**
 * 用户实体类 —— 映射 users 表
 *
 * 使用 MyBatis-Plus 注解:
 *   @TableName("users")     — 指定表名
 *   @TableId(type = AUTO)  — 主键自增
 *   @TableField(fill=...)  — 字段自动填充 (需配合 MetaObjectHandler 或数据库默认值)
 *   @TableLogic             — 逻辑删除标记 (deleted=1 表示已删除, 查询时自动过滤)
 */
@TableName("users")
public class User {
    /** 用户ID, 自增主键 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 登录用户名 */
    private String username;
    /** 登录密码 (MD5加密存储) */
    private String password;
    /** 用户昵称 */
    private String nickname;
    /** 手机号 */
    private String phone;
    /** 电子邮箱 */
    private String email;
    /** 头像URL */
    private String avatar;
    /** 创建时间, INSERT时自动填充 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /** 更新时间, INSERT/UPDATE时自动填充 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    /** 逻辑删除标记: 0=未删除, 1=已删除 */
    @TableLogic
    private Integer deleted;

    public User() {}

    // ====== Getter / Setter ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
    public Integer getDeleted() { return deleted; }
    public void setDeleted(Integer deleted) { this.deleted = deleted; }
}
