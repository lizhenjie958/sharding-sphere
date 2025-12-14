package com.jie.shardingsphere;

import com.jie.entity.OrderDO;
import com.jie.entity.OrderItemDO;
import com.jie.entity.OrderVO;
import com.jie.mapper.OrderItemMapper;
import com.jie.mapper.OrderMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * @Author ZhuPo
 * @date 2025/12/14 00:37
 */
@SpringBootTest
@Profile("horizontal")
public class RelationTests {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OrderItemMapper orderItemMapper;

    private String getOrderPrefix(){
        return "zfb-";
    }
    
    /**
     * 测试关联表插入
     */
    @Test
    public void testInsertOrderAndOrderItem(){

        for (long i = 1; i < 3; i++) {

            OrderDO order = new OrderDO();
            order.setOrderNo(getOrderPrefix() + i);
            order.setUserId(1L);
            orderMapper.insert(order);

            for (long j = 1; j < 3; j++) {
                OrderItemDO orderItem = new OrderItemDO();
                orderItem.setOrderNo(getOrderPrefix() + i);
                orderItem.setUserId(1L);
                orderItem.setPrice(new BigDecimal(10));
                orderItem.setCount(2);
                orderItemMapper.insert(orderItem);
            }
        }

        for (long i = 5; i < 7; i++) {

            OrderDO order = new OrderDO();
            order.setOrderNo(getOrderPrefix() + i);
            order.setUserId(2L);
            orderMapper.insert(order);

            for (long j = 1; j < 3; j++) {
                OrderItemDO orderItem = new OrderItemDO();
                orderItem.setOrderNo(getOrderPrefix() + i);
                orderItem.setUserId(2L);
                orderItem.setPrice(new BigDecimal(1));
                orderItem.setCount(3);
                orderItemMapper.insert(orderItem);
            }
        }

    }


    /**
     * 测试关联表查询
     *
     * - **如果不配置绑定表：测试的结果为8个SQL。**多表关联查询会出现笛卡尔积关联。
     * - **如果配置绑定表：测试的结果为4个SQL。** 多表关联查询不会出现笛卡尔积关联，关联查询效率将大大提升。
     *
     * `绑定表：`指分片规则一致的一组分片表。 使用绑定表进行多表关联查询时，必须使用分片键进行关联，否则会出现笛卡尔积关联或跨库关联，从而影响查询效率。
     */
    @Test
    public void testGetOrderAmount(){

        List<OrderVO> orderAmountList = orderMapper.getOrderAmount();
        orderAmountList.forEach(System.out::println);
    }
}
