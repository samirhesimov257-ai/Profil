package com.file_upload.dao.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name="person_profil")
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String userName,pP;
    String userSurname;
    Integer age;
    @OneToMany(mappedBy = "person",orphanRemoval = true)
    List<FileEnt> fileList;


}
