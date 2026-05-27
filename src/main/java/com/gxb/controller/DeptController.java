package com.gxb.controller;

import com.gxb.pojo.Dept;
import com.gxb.pojo.Result;
import com.gxb.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class DeptController {
    @Autowired
   private DeptService deptService;
    /**
     * 查询全部部门的信息
     */
     @GetMapping("/depts")
     public Result listDept() {
         log.info("查询全部部门的信息");
         List<Dept> list=deptService.findAll();
         return Result.success(list);
     }
     /**
      * 根据id删除部门
      */
     @DeleteMapping("/depts/{id}")
     public Result deleteDept(@PathVariable Integer id) {
         log.info("根据id删除部门");
         deptService.deleteById(id);
         return Result.success();
     }
     @PostMapping("/depts")
     public Result addDept(@RequestBody Dept dept) {
         log.info("添加部门");
         deptService.addDept(dept);
         return Result.success();
     }
     @GetMapping("/depts/{id}")
     public Result getDept(@PathVariable Integer id) {
         log.info("根据id查询部门");
         Dept dept=deptService.findById(id);
         return Result.success(dept);
     }
     @PutMapping("/depts/{id}")
     public Result updateDept(@PathVariable Integer id,@RequestBody Dept dept) {
         log.info("更新部门");
        dept.setId(id);
        deptService.updateDept(dept);
        return Result.success();
    }
    


}
