package com.xiangxin.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("task")
public class Task {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String title;
    private String description;
    private Integer assigneeId;
    private String status;
    private BigDecimal hours;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
