package com.example.util;

import com.aliyun.sdk.service.oss2.OSSClient;
import com.aliyun.sdk.service.oss2.credentials.CredentialsProvider;
import com.aliyun.sdk.service.oss2.credentials.EnvironmentVariableCredentialsProvider;
import com.aliyun.sdk.service.oss2.models.PutObjectRequest;
import com.aliyun.sdk.service.oss2.models.PutObjectResult;
import com.aliyun.sdk.service.oss2.transport.BinaryData;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Slf4j
@Component
public class AliyunOSSUtil {

    @Value("${aliyun.oss.region}")
    private String region;
    @Value("${aliyun.oss.endpoint}")
    private String endpoint;
    @Value("${aliyun.oss.bucket}")
    private String bucket;

    private OSSClient client;

    private static @NonNull String getKey(String originFilename) {
        String dir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String filename = UUID.randomUUID() + originFilename.substring(originFilename.lastIndexOf("."));
        String key = dir + "/" + filename;
        return key;
    }

    // 关闭 OSSClient（需显式调用）
    public void shutdown() {
        if (client == null) return;
        try {
            client.close();
        } catch (Exception e) {
            // 处理关闭异常
            log.error("Failed to close oss client: {}", e.getLocalizedMessage());
            throw new RuntimeException("Failed to close oss client", e.getCause());
        }
    }

    public String upload(byte[] content, String originFilename) throws Exception {

        String key = getKey(originFilename);
        OSSClient client = getClient();

        try {
            PutObjectResult result = client.putObject(PutObjectRequest.newBuilder()
                    .bucket(bucket)
                    .key(key)
                    .body(BinaryData.fromBytes(content))
                    .build());

            return getGeneratedURL(key);
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            throw e;
        }


    }

    private OSSClient getClient() {
        if (client == null) {
            CredentialsProvider credentialsProvider = new EnvironmentVariableCredentialsProvider();
            client = OSSClient.newBuilder()
                    .credentialsProvider(credentialsProvider)
                    .region(region)
                    .endpoint(endpoint)
                    .build();
        }
        return client;
    }

    private String getGeneratedURL(String key) {
        String[] split = endpoint.split("://");
        return split[0] + "://" + bucket + "." + split[1] + "/" + key;
    }
}
