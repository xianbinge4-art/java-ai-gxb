package com.gxb.mapper;

import com.gxb.pojo.Dept;
import com.gxb.pojo.Emp;
import com.gxb.pojo.Result;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

@Select("select id,name,update_time,create_time from dept order by update_time desc ")
    List<Dept> findAll();
@Delete("delete from dept where id = #{id}")
    int deleteById(Integer id);
@Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);
@Select("select id,name,update_time,create_time from dept where id = #{id}")
    Dept findById(Integer id);
@Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);


}
