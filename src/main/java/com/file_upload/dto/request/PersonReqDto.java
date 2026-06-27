package com.file_upload.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class PersonReqDto {
    private String userName;
    private String userSurname;
    private Integer age;
    private MultipartFile pP;

}
