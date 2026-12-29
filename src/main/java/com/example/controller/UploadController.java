package com.example.controller;


import com.example.pojo.Result;
import com.example.util.AliyunOSSUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequestMapping("/upload")
public class UploadController {

    @Autowired
    private AliyunOSSUtil aliyunOSSUtil;

    @PostMapping
    public Result<String> upload(@RequestParam("file") MultipartFile file) throws Exception {
        if (file.isEmpty()) {
            log.info("file is empty.");
            return Result.error("file is empty");
        }
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            log.info("filename is null");
            return Result.error("invalid filename");
        }
        log.info("upload file: {}", originalFilename);
        String url = aliyunOSSUtil.upload(file.getBytes(), originalFilename);
        log.info("upload success, url is {}", url);
        return Result.success(url);
    }
}
