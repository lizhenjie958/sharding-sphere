package com.jie.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @Author ZhuPo
 * @date 2025/12/13 17:54
 */
@TableName("t_user")
@Data
public class UserDO {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
}
