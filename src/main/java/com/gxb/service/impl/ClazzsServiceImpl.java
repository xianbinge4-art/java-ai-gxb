package com.gxb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gxb.mapper.ClazzsMapper;
import com.gxb.pojo.Clazzs;
import com.gxb.pojo.ClazzsQueryParam;
import com.gxb.pojo.PageResult;
import com.gxb.service.ClazzsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzsServiceImpl implements ClazzsService {
    @Autowired
    private ClazzsMapper clazzsMapper;

    @Override
    public Clazzs findById(Integer id) {
        return clazzsMapper.findById(id);
    }

    @Override
    public List<Clazzs> findAll() {
        return clazzsMapper.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        clazzsMapper.deleteById(id);
    }

    @Override
    public void PutClazzs(Clazzs c) {
        c.setUpdateTime(LocalDateTime.now());
        clazzsMapper.update(c);
    }

    @Override
    public void saveClazzs(Clazzs c) {
        c.setCreateTime(LocalDateTime.now());
        c.setUpdateTime(LocalDateTime.now());
        clazzsMapper.save(c);
    }

    @Override
    public PageResult<Clazzs> findPage(ClazzsQueryParam queryParam) {
        PageHelper.startPage(queryParam.getPage(), queryParam.getPageSize());
        List<Clazzs> rows = clazzsMapper.findPage(queryParam);
        Page<Clazzs> page = (Page<Clazzs>) rows;
        return new PageResult<>(page.getTotal(), page.getResult());
    }
}
