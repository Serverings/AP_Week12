package com.thymeleaf.demo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MahasiswaRepository extends JpaRepository<Mahasiswa, Long> {
    List<Mahasiswa> findByHadirTrue();
    List<Mahasiswa> findByHadirFalse();
}
