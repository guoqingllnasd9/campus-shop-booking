package com.campus.entity;

import lombok.Data;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String role; // ADMIN, STUDENT, MERCHANT
    private String name;
    private String className;
    private String studentId;
    private String phone;
    private Integer merchantId;
}
