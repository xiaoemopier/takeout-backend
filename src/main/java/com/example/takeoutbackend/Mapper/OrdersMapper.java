package com.example.takeoutbackend.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.takeoutbackend.entity.po.Merchant;
import com.example.takeoutbackend.entity.po.Orders;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {
}
