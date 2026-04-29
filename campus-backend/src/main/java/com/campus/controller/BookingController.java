package com.campus.booking.controller;

import com.campus.booking.entity.Order;
import com.campus.booking.entity.Shop;
import com.campus.booking.service.BookingService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class BookingController {

    @Resource
    private BookingService bookingService;

    @GetMapping("/shops")
    public Map<String, Object> shops() {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("data", bookingService.getShops());
        return res;
    }

    @PostMapping("/order")
    public Map<String, Object> add(@RequestBody Order order) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = bookingService.addOrder(order);
        res.put("code", ok ? 200 : 500);
        res.put("msg", ok ? "预约成功" : "该时段已满");
        return res;
    }

    @GetMapping("/orders")
    public Map<String, Object> orders(@RequestParam(required = false) Integer shopId) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", 200);
        res.put("data", bookingService.getOrders(shopId));
        return res;
    }

    @PostMapping("/confirm/{id}")
    public Map<String, Object> confirm(@PathVariable Integer id) {
        Map<String, Object> res = new HashMap<>();
        res.put("code", bookingService.confirm(id) ? 200 : 500);
        return res;
    }
}