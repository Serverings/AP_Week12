package com.thymeleaf.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Mahasiswa {
    
    @Id
    private Long nim;
    private String nama;
    private boolean hadir; 

    public Long getNim() { return nim; }
    public void setNim(Long nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public boolean isHadir() { return hadir; }
    public void setHadir(boolean hadir) { this.hadir = hadir; }
}