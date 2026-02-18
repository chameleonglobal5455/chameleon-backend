package com.chameleonglobal.chameleonsetwhitelabel.domain.dto;

import com.chameleonglobal.chameleonsetwhitelabel.domain.Roles;
import com.chameleonglobal.chameleonsetwhitelabel.domain.model.CityCit;
import com.google.gson.Gson;
import com.nimbusds.jose.shaded.gson.internal.LinkedTreeMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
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

    public static Roles buildRoles(LinkedTreeMap<String, LinkedTreeMap<String, String>> linkedTreeMapLinkedTreeMap) {
        Gson gson = new Gson();
        Type type = com.google.gson.reflect.TypeToken.getParameterized(Map.class, String.class, String.class).getType();
        String jsonString = gson.toJson(linkedTreeMapLinkedTreeMap, type);
        Roles roles = gson.fromJson(jsonString, Roles.class);
        return roles;
    }

    public static DefaultRecord.City buildCityInfo(CityCit cityCit, Constants.LANGUAGES_CODE languagesCode) {
        String citName = null;
        String stateProvice = null;

        if (languagesCode != null) {
            switch (languagesCode) {
                case ES:
                    citName = cityCit.getCitNameEs();
                    stateProvice = cityCit.getCitStateProviceEs();
                    break;
                case FR:
                    citName = cityCit.getCitNameFr();
                    stateProvice = cityCit.getCitStateProviceFr();
                    break;
                case IT:
                    citName = cityCit.getCitNameIt();
                    stateProvice = cityCit.getCitStateProviceIt();
                    break;
                case PT:
                    citName = cityCit.getCitNamePt();
                    stateProvice = cityCit.getCitStateProvicePt();
                    break;
                default:
                    citName = cityCit.getCitNameEn();
                    stateProvice = cityCit.getCitStateProviceEn();
                    break;
            }
        }

        if (citName == null || stateProvice == null) {
            citName = cityCit.getCitNameEn();
            stateProvice = cityCit.getCitStateProviceEn();
        }

        return new DefaultRecord.City(buildCountry(cityCit, languagesCode),
                cityCit.getId().toString() != null ? cityCit.getId().toString() : "",
                citName,
                stateProvice,
                buildGeoLocation(cityCit)
        );
    }

    public static DefaultRecord.Country buildCountry(CityCit cityCit, Constants.LANGUAGES_CODE languagesCode) {
        String countryName = null;

        if (languagesCode != null) {
            countryName = switch (languagesCode) {
                case ES -> cityCit.getCitCountry().getCtrNameEs();
                case FR -> cityCit.getCitCountry().getCtrNameFr();
                case IT -> cityCit.getCitCountry().getCtrNameIt();
                case PT -> cityCit.getCitCountry().getCtrNamePt();
                default -> cityCit.getCitCountry().getCtrNameEn();
            };
        }

        if (countryName == null)
            countryName = cityCit.getCitCountry().getCtrNameEn();

        return new DefaultRecord.Country(cityCit.getCitCountry().getCtrIso2() != null ? cityCit.getCitCountry().getCtrIso2() : "",
                countryName);
    }

    public static DefaultRecord.GeoLocation buildGeoLocation(CityCit cityCit) {
        BigDecimal latitude = null;
        BigDecimal longitude = null;

        if (cityCit.getCitLatitude() != null)
            latitude = BigDecimal.valueOf(cityCit.getCitLatitude()).setScale(5, RoundingMode.HALF_UP);

        if (cityCit.getCitLongitude() != null)
            longitude = BigDecimal.valueOf(cityCit.getCitLongitude()).setScale(5, RoundingMode.HALF_UP);

        return new DefaultRecord.GeoLocation(latitude, longitude);
    }

}
