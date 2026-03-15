package com.deploy.praktikum2.model.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.util.Date;

@Data
public class KtpAddRequest {

    @NotBlank
    private String nomorKtp;

    @NotBlank
    private String namaLengkap;

    private String alamat;

    private Date tanggalLahir;

    private String jenisKelamin;
}