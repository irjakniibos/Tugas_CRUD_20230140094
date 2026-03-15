package com.deploy.praktikum2.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;

@Data
public class KtpDto {

    private Integer id;
    private String nomorKtp;
    private String namaLengkap;
    private String alamat;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date tanggalLahir;

    private String jenisKelamin;
}