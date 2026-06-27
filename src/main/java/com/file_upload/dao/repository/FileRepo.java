package com.file_upload.dao.repository;

import com.file_upload.dao.entity.FileEnt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRepo extends JpaRepository<FileEnt, Long> {
}
