package com.chameleonglobal.chameleonsetcontroller.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class AWSConfig {
    @Value("${spring.key.aws-access-key}")
    private String AWS_CDN_ACCESS_KEY;

    @Value("${spring.key.aws-access-key-secret}")
    private String AWS_CDN_SECRET_KEY;


    @Bean
    public S3Client amazonS3() {
        Region region = Region.US_EAST_1;

        AwsBasicCredentials awsCreds = AwsBasicCredentials.create(
                AWS_CDN_ACCESS_KEY,
                AWS_CDN_SECRET_KEY);

        S3Client s3Client = S3Client.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCreds))
                .region(region)
                .build();

        return s3Client;
    }

}
