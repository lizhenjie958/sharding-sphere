package com.jie.shardingsphere;

import com.jie.entity.UserDO;
import com.jie.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import javax.annotation.Resource;
import java.util.List;

/**
 *  不添加@Transactional：insert对主库操作，select对从库操作
 *  添加@Transactional：则insert和select均对主库操作
 */
@SpringBootTest
@Profile("split")
class SplitTests {

    @Resource
    private UserMapper userMapper;

    /**
     * 写入数据的测试
     */
    @Test
    public void testInsert(){
        UserDO userDO = new UserDO();
        userDO.setName("张三丰");
        userMapper.insert(userDO);
    }

    @Test
    public void testSelectAll(){
        List<UserDO> users1 = userMapper.selectList(null);
        List<UserDO> users2 = userMapper.selectList(null);//执行第二次测试负载均衡
        users2.forEach(System.out::println);
    }


}
