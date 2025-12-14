package com.jie.shardingsphere;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.jie.entity.OrderDO;
import com.jie.mapper.OrderMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * @Author ZhuPo
 * @date 2025/12/13 22:44
 */
@SpringBootTest
@Profile("horizontal")
public class HorizontalTests {

    @Resource
    private OrderMapper orderMapper;

    /**
     * 水平分片：插入数据测试
     *
     * 分片规则：order表中`user_id`为偶数时，数据插入`server-order0服务器`，`user_id`为奇数时，数据插入`server-order1服务器`
     */
    @Test
    public void testInsertOrder(){

        OrderDO order = new OrderDO();
        order.setOrderNo("ATGUIGU001");
        order.setUserId(2L);
        order.setAmount(BigDecimal.valueOf(100));
        orderMapper.insert(order);
    }


    /**
     * 水平分片：分表插入数据测试
     */
    @Test
    public void testInsertOrderTableStrategy(){

        for (long i = 1; i < 5; i++) {

            OrderDO order = new OrderDO();
            order.setOrderNo(getOrderPrefix() + i);
            order.setUserId(1L);
            order.setAmount(new BigDecimal(100));
            orderMapper.insert(order);
        }

        for (long i = 5; i < 9; i++) {

            OrderDO order = new OrderDO();
            order.setOrderNo(getOrderPrefix() + i);
            order.setUserId(2L);
            order.setAmount(new BigDecimal(100));
            orderMapper.insert(order);
        }
    }

    private String getOrderPrefix(){
        return "zfb-";
    }

    /**
     * 水平分片：查询所有记录
     * 查询了两个数据源，每个数据源中使用UNION ALL连接两个表
     */
    @Test
    public void testShardingSelectAll(){

        List<OrderDO> orders = orderMapper.selectList(null);
        orders.forEach(System.out::println);
    }

    @Test
    public void testDeleteAll(){
        orderMapper.delete(null);
    }

    /**
     * 水平分片：根据user_id查询记录
     * 查询了一个数据源，每个数据源中使用UNION ALL连接两个表
     */
    @Test
    public void testShardingSelectByUserId(){

        QueryWrapper<OrderDO> orderQueryWrapper = new QueryWrapper<>();
        orderQueryWrapper.eq("user_id", 1L);
        List<OrderDO> orders = orderMapper.selectList(orderQueryWrapper);
        orders.forEach(System.out::println);
    }
}
