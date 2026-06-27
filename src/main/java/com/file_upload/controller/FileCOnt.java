package com.file_upload.controller;

import com.file_upload.dto.request.FileReqDto;
import com.file_upload.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/file")
@RequiredArgsConstructor
public class FileCOnt {
    private final FileUploadService fileUploadService;

    @PostMapping
    public void saveFile(@ModelAttribute FileReqDto dto) throws IOException {
//        var dto = new FileReqDto(person_id);
        fileUploadService.savePhoto(dto);
    }
}
