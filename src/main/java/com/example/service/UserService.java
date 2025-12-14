package com.example.service;

import cn.hutool.core.util.StrUtil;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

@Service
public class UserService<string> {

    @Resource
    private UserMapper userMapper;
    @Autowired
    private ListableBeanFactory listableBeanFactory;

    public PageInfo<User> selectPage(Integer pageNum, Integer pageSize, String name){
       PageHelper.startPage(pageNum,pageSize);
        List<User> List = userMapper.selectAll(name);
       return PageInfo.of(List);
   }
   public void deletById(Integer id) {
        userMapper.deleteById(id);
    }

    public void add(User user) {
        String username = user.getUsername();
        //校验账户是否重复
        User dbUser = userMapper.selectByUsername(username);
        if(dbUser  != null){
            throw new CustomException("新增失败！ 账号重复");
        }
        if(StrUtil.isBlank(user.getPassword())){
            user.setPassword("123");
        }
        if(StrUtil.isBlank(user.getName())){
            user.setName(user.getUsername());
        }
        user.getRole("普通用户");//默认用户的角色
        user.setAccount(BigDecimal.ZERO);//默认用户的账号余额
        userMapper.insert(user);
    }

    public void update(User user) {
        //user对象里面必须包含ID，否则无法更新数据
        userMapper.updateById(user);
    }
}
