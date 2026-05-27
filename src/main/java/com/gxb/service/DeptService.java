package com.gxb.service;

import com.gxb.pojo.Dept;
import com.gxb.pojo.Result;

import java.util.List;

public interface DeptService {

    List<Dept> findAll();

    void deleteById(Integer id);

    void addDept(Dept dept);

    Dept findById(Integer id);

    void updateDept(Dept dept);
}
