package com.gxb.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudentQueryParam {
    // 当前页码，默认值为 1
    private Integer page = 1;
    // 每页条数，默认值为 10
    private Integer pageSize = 10;

    // ID, 主键
    private Integer id;
    // 姓名
    private String name;
    // 学号
    private String no;
    // 性别, 1: 男, 2: 女
    private Integer gender;
    // 手机号
    private String phone;
    // 身份证号
    private String idCard;
    // 是否来自于院校, 1:是, 0:否
    private Integer isCollege;
    // 联系地址
    private String address;
    // 最高学历, 1:初中, 2:高中, 3:大专, 4:本科, 5:硕士, 6:博士
    private Integer degree;
    // 毕业时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate graduationDate;
    // 班级ID, 关联班级表ID
    private Integer clazzId;
    // 违纪次数
    private Integer violationCount;
    // 违纪扣分
    private Integer violationScore;
    // 创建时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    // 修改时间
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
