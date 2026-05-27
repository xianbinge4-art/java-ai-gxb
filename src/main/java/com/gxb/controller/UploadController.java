package com.gxb.controller;
import com.gxb.pojo.Result;
import com.gxb.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.lang.model.element.NestingKind;
import java.io.File;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController  {
    @Autowired
  private   AliyunOSSOperator aliyunOSSOperator;

   /* @PostMapping("/upload")
    public Result upload (String name, Integer age, MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            return Result.error("文件为空");
        }
        log.info("上传文件：{},姓名：{},年龄：{}", file.getOriginalFilename(), name, age);
        // 保存文件
        String fileName = file.getOriginalFilename();
        String suffix = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = UUID.randomUUID() + suffix;
        file.transferTo(new File("D:/develop/idea/TrainCode/web-ai-project02/tlias-web-mangement/src/main/resources/static/images/" + newFileName));
        return Result.success("文件上传成功");
    }*/
    @PostMapping("/upload")
    public  Result  upload (MultipartFile file) throws Exception{
        log.info("文件上传:{}",file.getOriginalFilename());
        //将文件交给oss储存管理
        String url= aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info(url.toString());
        return Result.success(url);
    }



}
