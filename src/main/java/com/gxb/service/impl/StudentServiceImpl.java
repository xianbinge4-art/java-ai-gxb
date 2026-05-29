package com.gxb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gxb.mapper.StudentMapper;
import com.gxb.pojo.PageResult;
import com.gxb.pojo.Student;
import com.gxb.pojo.StudentQueryParam;
import com.gxb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
   private StudentMapper  studentMapper;

    @Override
    public Student findById(Integer id) {
       return  studentMapper.findById(id);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.delete(ids);
    }

    @Override
    public void addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.save(student);
    }

    @Override
    public void putStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.put(student);

    }

    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.violation(id, score, LocalDateTime.now());
    }

    @Override
    public PageResult<Student> findPage(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        List<Student>  students=studentMapper.findPage(studentQueryParam);
        Page<Student>  page=(Page<Student>)students;
        return new PageResult<>(page.getTotal(), page.getResult());
    }




}
