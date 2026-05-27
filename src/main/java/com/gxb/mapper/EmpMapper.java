package com.gxb.mapper;

import com.gxb.pojo.Emp;
import com.gxb.pojo.EmpQueryParam;
import com.gxb.pojo.JobOption;
import com.gxb.pojo.Result;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/*员工信息*/
@Mapper
public interface EmpMapper {
    /**
     * 查询总记录数
     * @return
     *//*
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
     public long count();

    *//*分页查询*//*
    @Select("select e.*,d.name deptName from  emp e left join dept d on e.dept_id=d.id" +
            " order by e.update_time desc limit #{page},#{pageSize}")
  List<Emp> findPage(Integer page, Integer pageSize );*/
    /*@Select("select e.*,d.name deptName from  emp e left join dept d on e.dept_id=d.id" +
            " order by e.update_time desc")*/
    List<Emp> findAll(EmpQueryParam queryParam);

    @Insert("insert into emp (username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    void save(Emp emp);

    void delete(@Param("ids") List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    List<Map<String, Object>> countEmpJobData();


    List<Map<String,Object>> countGender();

    Emp selectByUsernameAndPassword(Emp emp);
}
