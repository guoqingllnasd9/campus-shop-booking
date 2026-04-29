package com.campus.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Product {
    private Integer id;
    private Integer merchantId;
    private String name;
    private BigDecimal price;
    private String type; // DISH, SOY_MILK, FRUIT
}
