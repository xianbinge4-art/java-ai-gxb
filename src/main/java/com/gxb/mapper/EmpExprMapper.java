package com.gxb.mapper;

import com.gxb.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/* 员工工作经历 */
@Mapper
public interface EmpExprMapper {

    void saveExpr(Emp emp);

    void deleteByEmpIds(@RequestParam List<Integer> ids);
}
