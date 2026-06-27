package com.file_upload.service;

import com.file_upload.dao.entity.FileEnt;
import com.file_upload.dao.repository.FileRepo;
import com.file_upload.dao.repository.PersonRepo;
import com.file_upload.dto.request.FileReqDto;
import com.file_upload.mapper.PersonMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
@RequiredArgsConstructor
public class FileUploadService {
    private final FileRepo repo;
    private final PersonRepo personRepo;
    private final PersonMapper mapper;
    private final S3Client s3Client;


    //    private final static String fileName = "C:\\Users\\huawei\\OneDrive\\Documentos\\file_upload/";
    @Value("${service.fileName}")
    String fileName;

    @Value("${cloud.aws.s3.bucket}")
    String bucketName;

    public void savePhoto(FileReqDto dto) throws IOException {
        var a = personRepo.findById(dto.getPerson_id()).orElseThrow(() -> new RuntimeException("Person not found!"));


        Files.createDirectories(Path.of(fileName + dto.getPerson_id() + "/photo"));
        String fileNames = fileName + "/" + dto.getPerson_id() + "/photo/" + dto.getFile().getOriginalFilename();
        File dest = new File(fileNames);
        dto.getFile().transferTo(dest);
        String url = "file_upload/" + dto.getPerson_id() + "/photo/" + dto.getFile().getOriginalFilename();

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(url)
                .contentType(dto.getFile().getContentType())
                .build();

        s3Client.putObject(
                request,
                RequestBody.fromFile(dest)
        );

        var ent = new FileEnt();
        ent.setUrl(url);
        ent.setFileName(fileNames);
        ent.setPerson(a);
        repo.save(ent);
    }


}
