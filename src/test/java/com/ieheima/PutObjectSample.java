//package com.ieheima;
//
//import com.aliyun.sdk.service.oss2.OSSClient;
//import com.aliyun.sdk.service.oss2.OSSClientBuilder;
//import com.aliyun.sdk.service.oss2.credentials.CredentialsProvider;
//import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
//import com.aliyun.sdk.service.oss2.models.*;
//import com.aliyun.sdk.service.oss2.transport.BinaryData;
//
//import java.nio.file.Files;
//import java.nio.file.Path;
//
//public class PutObjectSample {
//    public static void main(String[] args) throws Exception {
//        String region = "cn-shanghai";
//        String bucket = "java-tlias12-20";
//        String key = "OIP-C.jpg";
//
//        CredentialsProvider provider = new EnvironmentVariableCredentialsProvider();
//        OSSClientBuilder clientBuilder = OSSClient.newBuilder()
//                .credentialsProvider(provider)
//                .region(region);
//
//        try (OSSClient client = clientBuilder.build()) {
//
//            byte[] data = Files.readAllBytes(Path.of("E:/image/OIP-C.jpg"));
//
//            PutObjectResult result = client.putObject(PutObjectRequest.newBuilder()
//                            .bucket(bucket)
//                            .key(key)
//                            .contentType("image/jpeg")
//                            .body(BinaryData.fromBytes(data))
//                    .build());
//
//            System.out.printf("status code:%d, request id:%s, eTag:%s%n",
//                    result.statusCode(), result.requestId(), result.eTag());
//
//        } catch (Exception e) {
//            System.out.printf("error:%n%s", e);
//        }
//    }
//}
