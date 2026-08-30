package com.example.takeoutbackend.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.takeoutbackend.entity.po.Dish;
import com.example.takeoutbackend.entity.po.Merchant;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {
}
