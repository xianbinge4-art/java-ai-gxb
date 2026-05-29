package com.gxb.controller;

import com.gxb.mapper.StudentMapper;
import com.gxb.pojo.Result;
import com.gxb.pojo.Student;
import com.gxb.pojo.StudentQueryParam;
import com.gxb.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class StudentController {
    @Autowired
   private StudentService  studentService;


    @GetMapping("/students/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("根据id查询学生");
        Student student=studentService.findById(id);
        return Result.success(student);
    }

    @DeleteMapping("/students/{ids}")
    public Result deleteById(@PathVariable List<Integer> ids) {
        log.info("根据ids来删除学生:{}",ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }
   @PostMapping("/students")
    public Result save(@RequestBody Student student) {
        log.info("添加的学生的信息是:{}",student);
        studentService.addStudent(student);
        return Result.success();
   }
    @PutMapping("/students")
    public Result updateStudent( @RequestBody Student student){
        log.info("要修改的学生的id是{}",student.getId());
        studentService.putStudent(student);
        return Result.success();
    }

    @PutMapping("/students/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("violation student, id: {}, score: {}", id, score);
        studentService.violation(id, score);
        return Result.success();
    }

    @GetMapping("/students")
    public Result findPage(StudentQueryParam studentQueryParam){
        log.info("查询的学生的信息{}",studentQueryParam);
        return Result.success(studentService.findPage(studentQueryParam));




    }


}
