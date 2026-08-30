package com.example.takeoutbackend.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.takeoutbackend.entity.po.Merchant;
import com.example.takeoutbackend.entity.po.OrdersItem;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrdersItemMapper extends BaseMapper<OrdersItem> {
}
