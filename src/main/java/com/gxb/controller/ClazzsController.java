package com.gxb.controller;

import com.gxb.pojo.Clazzs;
import com.gxb.pojo.ClazzsQueryParam;
import com.gxb.pojo.Result;
import com.gxb.service.ClazzsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class ClazzsController {
    @Autowired
     private ClazzsService clazzsService;
    /*根据id查询班级*/
    @GetMapping("/clazzs/{id}")
    public Result findById(@PathVariable Integer id) {
      Clazzs c = clazzsService.findById(id);
        return Result.success(c);
    }
    /*查询所有班级*/
    @GetMapping("/clazzs/list")
    public Result findAll() {
        List<Clazzs> list = clazzsService.findAll();
        return Result.success(list);
    }
    /*根据id删除班级*/
    @DeleteMapping("/clazzs/{id}")
    public Result deleteById(@PathVariable Integer id) {
        log.info("根据id删除班级");
        clazzsService.deleteById(id);
        return Result.success();

    }
    /*根据id修改班级信息*/
    @PutMapping("/clazzs/{id}")
    public Result update(@PathVariable Integer id,@RequestBody Clazzs c) {
        log.info("修改班级的id是{}",id);
        c.setId(id);
        clazzsService.PutClazzs(c);
        return Result.success();
    }
    /*根据id添加班级*/
    @PostMapping("/clazzs")
    public Result save(@RequestBody Clazzs c) {
        clazzsService.saveClazzs(c);
        return Result.success();
    }
    @GetMapping("/clazzs")
    public Result  page(ClazzsQueryParam queryParam){
       log.info("查询的班级信息是:{}", queryParam);
       return Result.success(clazzsService.findPage(queryParam));



    }




}
