package com.deploy.praktikum2.service.Impl;

import com.deploy.praktikum2.mapper.KtpMapper;
import com.deploy.praktikum2.model.dto.KtpAddRequest;
import com.deploy.praktikum2.model.dto.KtpDto;
import com.deploy.praktikum2.model.entity.Ktp;
import com.deploy.praktikum2.repository.KtpRepository;
import com.deploy.praktikum2.service.KtpService;
import com.deploy.praktikum2.util.ValidationUtil;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class KtpServiceImpl implements KtpService {

    private final KtpRepository ktpRepository;
    private final ValidationUtil validationUtil;

    public KtpServiceImpl(KtpRepository ktpRepository, ValidationUtil validationUtil) {
        this.ktpRepository = ktpRepository;
        this.validationUtil = validationUtil;
    }

    @Override
    public KtpDto addKtp(KtpAddRequest request) {

        validationUtil.validate(request);

        if(ktpRepository.findByNomorKtp(request.getNomorKtp()).isPresent()){
            throw new RuntimeException("Nomor KTP sudah ada");
        }

        Ktp ktp = Ktp.builder()
                .nomorKtp(request.getNomorKtp())
                .namaLengkap(request.getNamaLengkap())
                .alamat(request.getAlamat())
                .tanggalLahir(request.getTanggalLahir())
                .jenisKelamin(request.getJenisKelamin())
                .build();

        ktpRepository.save(ktp);

        return KtpMapper.MAPPER.toDto(ktp);
    }

    @Override
    public List<KtpDto> getAllKtp() {

        List<Ktp> ktps = ktpRepository.findAll();
        List<KtpDto> result = new ArrayList<>();

        for(Ktp ktp : ktps){
            result.add(KtpMapper.MAPPER.toDto(ktp));
        }

        return result;
    }

    @Override
    public KtpDto getKtpById(Integer id) {

        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data tidak ditemukan"));

        return KtpMapper.MAPPER.toDto(ktp);
    }

    @Override
    public KtpDto updateKtp(Integer id, KtpAddRequest request) {

        validationUtil.validate(request);

        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data tidak ditemukan"));

        ktp.setNomorKtp(request.getNomorKtp());
        ktp.setNamaLengkap(request.getNamaLengkap());
        ktp.setAlamat(request.getAlamat());
        ktp.setTanggalLahir(request.getTanggalLahir());
        ktp.setJenisKelamin(request.getJenisKelamin());

        ktpRepository.save(ktp);

        return KtpMapper.MAPPER.toDto(ktp);
    }

    @Override
    public void deleteKtp(Integer id) {

        Ktp ktp = ktpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data tidak ditemukan"));

        ktpRepository.delete(ktp);
    }
}
