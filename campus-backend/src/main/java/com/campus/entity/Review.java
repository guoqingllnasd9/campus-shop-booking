package com.campus.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Review {
    private Integer id;
    private Integer bookingId;
    private Integer studentId;
    private Integer productId;
    private String content;
    private LocalDateTime reviewDate;
    
    // 非数据库字段
    private String studentName;
    private String productName;
}
