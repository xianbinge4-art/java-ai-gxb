package com.gxb.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Clazzs {


    // ID
    private Integer id;

    // 班级名称
    private String name;

    // 班级教室
    private String room;

    // 开课时间
    private LocalDate beginDate;

    // 结课时间
    private LocalDate endDate;

    // 班主任ID
    private Integer masterId;

    // 班主任姓名
    private String masterName;

    // 学科
    // 1:java, 2:前端, 3:大数据, 4:Python, 5:Go, 6:嵌入式
    private Integer subject;

    // 创建时间
    private LocalDateTime createTime;

    // 修改时间
    private LocalDateTime updateTime;

    // 班级状态
    private String status;
}
