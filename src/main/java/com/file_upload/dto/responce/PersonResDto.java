package com.file_upload.dto.responce;

import com.file_upload.dto.request.FileReqDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor

public class PersonResDto {
    private String userName;
    private String userSurname;
    private Integer age;
    private List<FileReqDto> fileList;
}
