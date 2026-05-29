package com.gxb.service.impl;

import com.gxb.mapper.ClazzsMapper;
import com.gxb.mapper.EmpMapper;
import com.gxb.mapper.StudentMapper;
import com.gxb.pojo.JobOption;
import com.gxb.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private ClazzsMapper clazzsMapper;
    @Autowired
    StudentMapper studentMapper;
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

    @Override
    public Map<String, Object> getClazzStudentData() {
        List<Map<String, Object>> list = clazzsMapper.getClazzCount();
        List<String> clazzList = new ArrayList<>();
        List<Integer> dataList = new ArrayList<>();
        for (Map<String, Object> map : list) {
            clazzList.add(String.valueOf(getMapValue(map, "clazzName", "clazzname", "clazz_name", "name")));
            Object studentCount = getMapValue(map, "studentCount", "studentcount", "student_count", "value");
            dataList.add(((Number) studentCount).intValue());
        }
        Map<String, Object> result = new HashMap<>();
        result.put("clazzList", clazzList);
        result.put("dataList", dataList);
        return result;
    }

    @Override
    public List<Map<String, Object>> getStudentDegree() {
        return studentMapper.getDegree();
    }

    private Object getMapValue(Map<String, Object> map, String... keys) {
        for (String key : keys) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
        }
        return null;
    }

}
