package com.gxb.service;

import com.gxb.pojo.PageResult;
import com.gxb.pojo.Student;
import com.gxb.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {

    Student findById(Integer id);

    void deleteByIds(List<Integer> ids);

    void addStudent(Student student);

    void putStudent(Student student);

    void violation(Integer id, Integer score);

    PageResult<Student> findPage(StudentQueryParam studentQueryParam);
}
