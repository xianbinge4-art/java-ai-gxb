package com.gxb.service;

import com.gxb.pojo.JobOption;

import java.util.List;
import java.util.Map;


public interface ReportService {

   JobOption getEmpJobData();

    List<Map<String,Object>> getGendr();

    Map<String, Object> getClazzStudentData();

    List<Map<String, Object>> getStudentDegree();
}
