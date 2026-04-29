package com.campus.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Booking {
    private Integer id;
    private Integer studentId;
    private Integer productId;
    private LocalDate bookingDate;
    private Integer count;
    private LocalDateTime createTime;
    
    // 非数据库字段
    private String productName;
    private String merchantName;
    private String studentName;
}
