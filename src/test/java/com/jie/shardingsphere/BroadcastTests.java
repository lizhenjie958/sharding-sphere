package com.jie.shardingsphere;

import com.jie.entity.DictDO;
import com.jie.mapper.DictMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author ZhuPo
 * @date 2025/12/14 01:03
 */
@SpringBootTest
@Profile("horizontal")
public class BroadcastTests {

    @Resource
    private DictMapper dictMapper;

    /**
     * 广播表：每个服务器中的t_dict同时添加了新数据
     */
    @Test
    public void testBroadcast(){

        DictDO dict = new DictDO();
        dict.setDictType("type1");
        dictMapper.insert(dict);
    }

    /**
     * 查询操作，只从一个节点获取数据
     * 随机负载均衡规则
     */
    @Test
    public void testSelectBroadcast(){

        List<DictDO> dicts = dictMapper.selectList(null);
        dicts.forEach(System.out::println);
    }
}
