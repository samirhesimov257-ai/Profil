package com.file_upload.controller;

import com.file_upload.dto.request.PersonReqDto;
import com.file_upload.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonCont {
    private final PersonService service ;

    @PostMapping
    public void addPerson(@ModelAttribute PersonReqDto dto) throws IOException {
        service.savePerson(dto);
    }
}
