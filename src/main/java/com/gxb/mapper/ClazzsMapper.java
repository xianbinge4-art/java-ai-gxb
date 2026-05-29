package com.gxb.mapper;

import com.gxb.pojo.Clazzs;
import com.gxb.pojo.ClazzsQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface ClazzsMapper {
@Select("select * from clazzs where id = #{id}")
    Clazzs findById(Integer id);
@Select("select * from clazzs")
    List<Clazzs> findAll();
@Delete("delete from clazzs where id = #{id}")
    void deleteById(Integer id);

    void update(Clazzs c);

    @Insert("insert into clazzs (name, room, begin_date, end_date, master_id, subject, create_time, update_time) " +
            "values (#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject}, #{createTime}, #{updateTime})")
    void save(Clazzs c);

    List<Clazzs> findPage(ClazzsQueryParam queryParam);

    List<Map<String, Object>> getClazzCount();
}
