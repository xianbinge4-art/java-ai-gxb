package com.gxb.pojo;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Data
public class EmpQueryParam {
     /**
 * 当前页码，默认值为 1
 */
private Integer page = 1;

/**
 * 每页条数，默认值为 10
 */
private Integer pageSize = 10;

/**
 * 员工姓名（模糊查询）
 */
private String name;

/**
 * 员工性别（1-男，0-女）
 */
private Integer gender;

/**
 * 入职日期范围开始
 */
@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate begin;

/**
 * 入职日期范围结束
 */
@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate end;

}
