package com.gxb.controller;

import com.gxb.pojo.JobOption;
import com.gxb.pojo.Result;
import com.gxb.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
   private ReportService reportService;


    @GetMapping("/empJobData")
    public Result GetempJobData(){
        log.info("统计员工职位人数");
        JobOption jobOption=reportService.getEmpJobData();
        return Result.success(jobOption);
    }


    @GetMapping("empGenderData")
    public Result GetempGenderData(){
        List<Map<String,Object>>  list= reportService.getGendr();
        return Result.success(list);
    }

    @GetMapping("studentCountData")
    public Result GetstudentCountData(){
        Map<String,Object>  map= reportService.getClazzStudentData();
        return Result.success(map);
    }



    @GetMapping("studentDegreeData")
    public Result GetstudentDegreeData(){
        List<Map<String,Object>> list=reportService.getStudentDegree();
        return Result.success(list);
    }
}
