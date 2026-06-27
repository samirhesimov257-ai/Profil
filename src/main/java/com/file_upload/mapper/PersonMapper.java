package com.file_upload.mapper;

import com.file_upload.dao.entity.FileEnt;
import com.file_upload.dao.entity.Person;
import com.file_upload.dto.request.FileReqDto;
import com.file_upload.dto.request.PersonReqDto;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

//@Mapper(componentModel = "spring")
@Component
public class PersonMapper {
//    Person toEnt(PersonReqDto dto);
//    FileEnt toFileEnt(FileReqDto dto);
    public Person toEnt(PersonReqDto dto){
        return new Person().builder()
                .userName(dto.getUserName())
                .userSurname(dto.getUserSurname())
                .age(dto.getAge())
                .build();
    }
}
