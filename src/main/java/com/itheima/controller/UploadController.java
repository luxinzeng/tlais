package com.itheima.controller;

//import com.aliyun.sdk.service.oss2.OSSClient;
//import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
//import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
//import com.aliyun.sdk.service.oss2.transport.BinaryData;
import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
//
////    @Value("${OSS_REGION:}")
////    private String region;
////
////    @Value("${OSS_BUCKET:}")
////    private String bucket;
////
////    @PostMapping("/upload")
////    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
////        if (file.isEmpty()) {
////            return Result.error("请选择图片");
////        }
////
////        byte[] bytes = file.getBytes();
////        String format = imageFormat(bytes);
////        String extension = switch (format) {
////            case "jpeg" -> "jpg";
////            case "png", "gif" -> format;
////            default -> null;
////        };
////        if (extension == null) {
////            return Result.error("仅支持 JPEG、PNG 和 GIF 图片");
////        }
////        if (region.isBlank() || bucket.isBlank()) {
////            return Result.error("请配置 OSS_REGION 和 OSS_BUCKET");
////        }
////
////        String key = "employees/" + UUID.randomUUID() + "." + extension;
////        try (OSSClient client = OSSClient.newBuilder()
////                .region(region)
////                .credentialsProvider(new EnvironmentVariableCredentialsProvider())
////                .build()) {
////            client.putObject(PutObjectRequest.newBuilder()
////                    .bucket(bucket)
////                    .key(key)
////                    .contentType("image/" + format)
////                    .body(BinaryData.fromBytes(bytes))
////                    .build());
////        } catch (Exception ex) {
////            log.warn("OSS image upload failed ({})", ex.getClass().getSimpleName());
////            return Result.error("图片上传到 OSS 失败，请检查凭据、地域及 Bucket 权限");
////        }
////
////        return Result.success("https://" + bucket + ".oss-" + region + ".aliyuncs.com/" + key);
////    }
////
////    private String imageFormat(byte[] bytes) throws IOException {
////        try (var input = ImageIO.createImageInputStream(new ByteArrayInputStream(bytes))) {
////            if (input == null) {
////                return "";
////            }
////            var readers = ImageIO.getImageReaders(input);
////            if (!readers.hasNext()) {
////                return "";
////            }
////            var reader = readers.next();
////            try {
////                return reader.getFormatName().toLowerCase(Locale.ROOT);
////            } finally {
////                reader.dispose();
////            }
////        }
////    }
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传:,{}",file.getOriginalFilename());
        //将文件交给OSS存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS:,{}",url);
        return Result.success(url);

    }
}
