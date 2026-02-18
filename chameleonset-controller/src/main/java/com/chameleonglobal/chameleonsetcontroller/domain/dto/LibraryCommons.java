package com.chameleonglobal.chameleonsetcontroller.domain.dto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class LibraryCommons {
    final S3Client s3Client;

    @Value("${spring.key.aws-s3-bucket-name}")
    String bucketName;

    public LibraryCommons(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String uploadFileToS3Bucket(String pathType, MultipartFile multipartFile) {
        String url = "";
        try {
            String fileExtension = StringUtils.getFilenameExtension(multipartFile.getOriginalFilename());
            String fileName = StringUtils.getFilename(multipartFile.getOriginalFilename()).replace("." + fileExtension, "");

            String uniqueFileName = pathType + fileName + "-" + System.currentTimeMillis() + "." + fileExtension;

            Logger.getLogger(this.getClass().getName()).log(Level.INFO, "Start File upload: " + uniqueFileName);

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(uniqueFileName)
                    .contentType(multipartFile.getContentType())
                    .contentDisposition("inline; filename=" + multipartFile.getOriginalFilename()).acl(ObjectCannedACL.PUBLIC_READ).build();

            s3Client.putObject(putObjectRequest, RequestBody.fromInputStream(multipartFile.getInputStream(), multipartFile.getSize()));

            GetUrlRequest request = GetUrlRequest.builder().bucket(bucketName).key(uniqueFileName).build();
            url = s3Client.utilities().getUrl(request).toExternalForm();

            Logger.getLogger(this.getClass().getName()).log(Level.INFO, "File uploaded successfully: " + url);
        } catch (IOException e) {
            Logger.getLogger(this.getClass().getName()).log(Level.INFO, "File upload is failed.");
            Logger.getAnonymousLogger(this.getClass().getName()).log(Level.SEVERE, "Error = {} while uploading file.", e.getMessage());
        }

        return url;
    }

    public boolean deleteFileToS3Bucket(String filePath) throws Exception {
        URL uri = new URL(filePath);
        String path = uri.getPath();

        if (path.substring(0, 1).equals("/"))
            path = path.substring(1);

        path = URLDecoder.decode(path, StandardCharsets.UTF_8);

        DeleteObjectRequest putObjectRequest = DeleteObjectRequest.builder().bucket(bucketName).key(path).build();
        DeleteObjectResponse putObjectResponse = s3Client.deleteObject(putObjectRequest);

        return putObjectResponse.sdkHttpResponse().isSuccessful();
    }

}
