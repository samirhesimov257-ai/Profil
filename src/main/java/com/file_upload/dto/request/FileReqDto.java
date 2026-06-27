package com.file_upload.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor

public class FileReqDto {
    private MultipartFile file;
    private Long person_id;
}
