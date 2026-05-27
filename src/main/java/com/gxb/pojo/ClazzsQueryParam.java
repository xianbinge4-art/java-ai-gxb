package com.gxb.pojo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ClazzsQueryParam {
    private Integer page = 1;
    private Integer pageSize = 10;

    private Integer id;
    private String name;
    private String room;
    private LocalDate beginDate;
    private LocalDate endDate;
    private Integer masterId;
    private Integer subject;
}