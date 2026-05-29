package com.gxb.mapper;

import com.gxb.pojo.Student;
import com.gxb.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
@Select("select * from student where id = #{id}")
    Student findById(Integer id);

    void delete(@Param("ids") List<Integer> ids);
    @Insert("insert into student (" +
            "name, no, gender, phone, id_card, is_college, address, degree, " +
            "graduation_date, clazz_id, violation_count, violation_score, create_time, update_time" +
            ") values (" +
            "#{name}, #{no}, #{gender}, #{phone}, #{idCard}, #{isCollege}, #{address}, #{degree}, " +
            "#{graduationDate}, #{clazzId}, #{violationCount}, #{violationScore}, #{createTime}, #{updateTime}" +
            ")")
    void save(Student student);

    void put(Student student);

    void violation(@Param("id") Integer id,
                   @Param("score") Integer score,
                   @Param("updateTime") LocalDateTime updateTime);

    List<Student> findPage(StudentQueryParam studentQueryParam);

    List<Map<String, Object>> getDegree();
}
