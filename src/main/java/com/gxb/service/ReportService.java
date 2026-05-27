package com.gxb.service;

import com.gxb.pojo.JobOption;
import com.gxb.pojo.Result;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface ReportService {

   JobOption getEmpJobData();

    List<Map<String,Object>> getGendr();
}
