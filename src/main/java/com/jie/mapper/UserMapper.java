package com.jie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jie.entity.UserDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author ZhuPo
 * @date 2025/12/13 17:55
 */
@Mapper
public interface UserMapper extends BaseMapper<UserDO> {
}
