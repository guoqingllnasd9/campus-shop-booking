package com.campus.booking.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.booking.entity.Order;
import com.campus.booking.entity.Shop;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ShopMapper extends BaseMapper<Shop> {}

@Mapper
interface OrderMapper extends BaseMapper<Order> {}