package com.file_upload.service;

import com.amazonaws.HttpMethod;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.file_upload.dao.repository.PersonRepo;
import com.file_upload.dto.request.PersonReqDto;
import com.file_upload.mapper.PersonMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepo personRepo;
    private final PersonMapper mapper;
    private final S3Client s3Client;
    private final AmazonS3 amazonS3 ;

    //    public void savePerson(PersonReqDto dto){
//        personRepo.save(mapper.toEnt(dto));
//    }
//    private final static String fileName = "C:\\Users\\huawei\\OneDrive\\Documentos\\file_upload/";
    @Value("${service.fileName}")
    String fileName;
    @Value("${cloud.aws.s3.bucket}")
    String bucketName;
@Transactional
    public void savePerson(PersonReqDto dto) throws IOException {

        var user = mapper.toEnt(dto);
        personRepo.save(user);
        String url = "file_upload/" + user.getId() + "/" + dto.getPP().getOriginalFilename();

    PutObjectRequest request= PutObjectRequest.builder()
            .bucket(bucketName)
            .key(url)
            .contentType(dto.getPP().getContentType())
            .build();

    s3Client.putObject(
            request,
            RequestBody.fromBytes(dto.getPP().getBytes())
    );

    GeneratePresignedUrlRequest requestG =
            new GeneratePresignedUrlRequest(bucketName, url)
                    .withMethod(HttpMethod.GET)
                    .withExpiration(new Date(System.currentTimeMillis() + 1000 * 60));

    URL urlw = amazonS3.generatePresignedUrl(requestG);
    user.setPP(urlw.toString());




        Files.createDirectories(Path.of(fileName + user.getId()));
        File dist = new File(fileName + "/" + user.getId() + "/" + dto.getPP().getOriginalFilename());
        dto.getPP().transferTo(dist);
    }
}
