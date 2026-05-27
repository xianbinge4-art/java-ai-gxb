package com.gxb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gxb.mapper.EmpExprMapper;
import com.gxb.mapper.EmpMapper;
import com.gxb.pojo.*;
import com.gxb.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceimpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;


    /*@Override
    public PageResult<Emp> findPage(Integer page, Integer pageSize) {
        long total = empMapper.count();
        PageResult<Emp> pageResult = new PageResult<>();
        pageResult.setTotal(total);
        pageResult.setRows(empMapper.findPage((page - 1) * pageSize, pageSize));
        return pageResult;
    }*/

    /**
     * 基于pagehelper分页查询
     */
    @Override
    public PageResult<Emp> findPage(EmpQueryParam queryParam) {
        PageHelper.startPage(queryParam.getPage(), queryParam.getPageSize());
        List<Emp> rows = empMapper.findAll(queryParam);
        Page<Emp> p = (Page<Emp>) rows;
        return new PageResult<>(p.getTotal(), p.getResult());

    }

    @Override
    @Transactional
    public void save(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.save(emp);
        List<EmpExpr> list=emp.getList();
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(e->{e.setEmpId(emp.getId());});
            empExprMapper.saveExpr(emp);
        }

    }
    @Transactional
    public void delete(List<Integer> ids) {
        empExprMapper.deleteByEmpIds(ids);
        empMapper.delete(ids);

    }

    @Override
    public Emp getInfo(Integer id){
        return empMapper.getInfo(id);

    }
@Transactional(rollbackFor=Exception.class)
    @Override
    public void update( Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        List<EmpExpr> list=emp.getList();
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(e->{e.setEmpId(emp.getId());});
            empExprMapper.saveExpr(emp);
        }

    }

    @Override
    public LoginInfo login(Emp emp) {
       Emp e= empMapper.selectByUsernameAndPassword(emp);
       if(e!=null){
           log.info("登录成功,员工信息:{}",e);
          /* 生成jwt令牌*/
           Map<String,Object> map = new HashMap<>();
           map.put("id",e.getId());
           map.put("username",e.getUsername());

           JwtUtils jwtUtils=new JwtUtils();
           String token=jwtUtils.generateJwt(map);
           return new LoginInfo(e.getId(),e.getUsername(),e.getName(),token);
       }
       return null;
    }
}
