package com.campus.entity;

import lombok.Data;

@Data
public class Merchant {
    private Integer id;
    private String name;
    private String type; // DISH, SOY_MILK, FRUIT
}
