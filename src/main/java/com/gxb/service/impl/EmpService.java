package com.gxb.service.impl;

import com.gxb.pojo.Emp;
import com.gxb.pojo.EmpQueryParam;
import com.gxb.pojo.LoginInfo;
import com.gxb.pojo.PageResult;

import java.util.List;

public interface EmpService {

    /*分页查询*/


    PageResult<Emp> findPage(EmpQueryParam queryParam);
    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update( Emp emp);

    LoginInfo login(Emp emp);
}
