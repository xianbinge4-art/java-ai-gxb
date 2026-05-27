package com.gxb.service.impl;

import com.gxb.mapper.EmpMapper;
import com.gxb.pojo.JobOption;
import com.gxb.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Override
    public JobOption getEmpJobData() {
      List<Map<String,Object>> list= empMapper.countEmpJobData();
      List<String> poslist =new ArrayList<>();
      List<Integer> numlist=new ArrayList<>();
        for (Map<String, Object> map : list) {
            poslist.add((String) map.get("pos"));
            numlist.add(((Number) map.get("num")).intValue());
        }
        JobOption jobOption=new JobOption(poslist,numlist);
        return jobOption;


    }

    @Override
    public List<Map<String,Object>> getGendr() {
        return empMapper.countGender();

    }


}
