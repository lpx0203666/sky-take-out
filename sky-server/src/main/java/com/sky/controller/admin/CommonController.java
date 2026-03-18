package com.sky.controller.admin;


import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.logging.Logger;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/admin/common")
@Slf4j
public class CommonController {
    @Autowired
    AliOssUtil aliOssUtil;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        try {

            String objectName = file.getOriginalFilename();
            String extension = objectName.substring(objectName.lastIndexOf("."));
            String objectNameNew = System.currentTimeMillis() + extension;
            String uploadUrl = aliOssUtil.upload(file.getBytes(), objectNameNew);
            return Result.success(uploadUrl);
        } catch (Exception e) {
            log.info("文件上传失败:{}", e.getMessage());
            return Result.error("文件上传失败");
        }

    }
}
