package com.jie.controller;

import com.jie.entity.UserDO;
import com.jie.mapper.UserMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author ZhuPo
 * @date 2025/12/13 20:19
 */
@RestController
@RequestMapping("/split")
public class TestSplitController {


    @Resource
    private UserMapper userMapper;

    /**
     * 测试负载均衡策略
     */
    @GetMapping("selectAll")
    public void selectAll(){
        List<UserDO> users = userMapper.selectList(null);
        users.forEach(System.out::println);
    }
}
