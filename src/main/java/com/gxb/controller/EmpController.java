package com.gxb.controller;

import com.gxb.pojo.Emp;
import com.gxb.pojo.EmpQueryParam;
import com.gxb.pojo.Result;
import com.gxb.service.impl.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;
    /*分页查询*/
    @GetMapping("/emps")
    public Result list(EmpQueryParam queryParam) {
        log.info("page = {}, pageSize = {},name = {},gender = {},begin = {},end = {}",
                queryParam.getPage(), queryParam.getPageSize(), queryParam.getName(), queryParam.getGender(), queryParam.getBegin(), queryParam.getEnd());
        return Result.success(empService.findPage(queryParam));
    }
    @PostMapping("/emps")
    public Result addEmp(@RequestBody Emp emp) {
        log.info("emp = {}", emp);
        empService.save(emp);
        return Result.success();
    }
    @DeleteMapping("/emps")
    public Result deleteEmp(@RequestParam List<Integer> Ids) {
        log.info("ids = {}", Ids);
        empService.delete(Ids);
        return Result.success();
    }
    @GetMapping("/emps/{id}")
    public Result getEmpById(@PathVariable Integer id) {
        log.info("id = {}", id);
       Emp emp=empService.getInfo(id);
        return Result.success(emp);
    }
    @PutMapping("/emps")
    public Result updateEmp( @RequestBody Emp emp) {
        log.info("要修改的员工的id为 = {}", emp.getId());
        empService.update(emp);
        return Result.success();
    }


}
