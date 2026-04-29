package com.campus.booking.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.campus.booking.entity.Order;
import com.campus.booking.entity.Shop;
import com.campus.booking.mapper.OrderMapper;
import com.campus.booking.mapper.ShopMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Resource
    private ShopMapper shopMapper;

    @Resource
    private OrderMapper orderMapper;

    // 获取所有商家
    public List<Shop> getShops() {
        return shopMapper.selectList(null);
    }

    // 预约
    public boolean addOrder(Order order) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("shop_id", order.getShopId())
               .eq("book_date", order.getBookDate());
        int count = orderMapper.selectCount(wrapper);

        Shop shop = shopMapper.selectById(order.getShopId());
        if (count >= shop.getMaxCount()) return false;

        order.setStatus("待确认");
        order.setCreateTime(LocalDateTime.now());
        return orderMapper.insert(order) > 0;
    }

    // 订单列表
    public List<Order> getOrders(Integer shopId) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        if (shopId != null) wrapper.eq("shop_id", shopId);
        return orderMapper.selectList(wrapper);
    }

    // 确认订单
    public boolean confirm(Integer id) {
        Order order = new Order();
        order.setId(id);
        order.setStatus("已确认");
        return orderMapper.updateById(order) > 0;
    }
}