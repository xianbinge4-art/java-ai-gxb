package com.gxb.service;

import com.gxb.pojo.Clazzs;
import com.gxb.pojo.ClazzsQueryParam;
import com.gxb.pojo.PageResult;

import java.util.List;

public interface ClazzsService {

    Clazzs findById(Integer id);

    List<Clazzs> findAll();

    void deleteById(Integer id);

    void PutClazzs( Clazzs c);

    void saveClazzs(Clazzs c);

    PageResult<Clazzs> findPage(ClazzsQueryParam queryParam);;
}
