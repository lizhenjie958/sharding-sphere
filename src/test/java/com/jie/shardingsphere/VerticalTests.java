package com.jie.shardingsphere;

import com.jie.entity.OrderDO;
import com.jie.entity.UserDO;
import com.jie.mapper.OrderMapper;
import com.jie.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * @Author ZhuPo
 * @date 2025/12/13 22:12
 */
@SpringBootTest
@Profile("vertical")
public class VerticalTests {
    @Resource
    private UserMapper userMapper;

    @Resource
    private OrderMapper orderMapper;

    /**
     * 垂直分片：插入数据测试
     */
    @Test
    public void testInsertOrderAndUser(){

        UserDO user = new UserDO();
        user.setName("强哥");
        userMapper.insert(user);

        OrderDO order = new OrderDO();
        order.setOrderNo("ATGUIGU001");
        order.setUserId(user.getId());
        order.setAmount(BigDecimal.valueOf(100));
        orderMapper.insert(order);

    }

    /**
     * 垂直分片：查询数据测试
     */
    @Test
    public void testSelectFromOrderAndUser(){
        UserDO user = userMapper.selectById(1L);
        OrderDO order = orderMapper.selectById(1L);
    }
}
