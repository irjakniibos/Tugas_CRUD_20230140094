package com.deploy.praktikum2.controller;


import com.deploy.praktikum2.model.dto.KtpAddRequest;
import com.deploy.praktikum2.model.dto.KtpDto;
import com.deploy.praktikum2.service.KtpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/ktp")
public class KtpController {

    private final KtpService ktpService;

    public KtpController(KtpService ktpService) {
        this.ktpService = ktpService;
    }

    @PostMapping
    public ResponseEntity<?> addKtp(@RequestBody KtpAddRequest request){

        KtpDto result = ktpService.addKtp(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping
    public List<KtpDto> getAll(){
        return ktpService.getAllKtp();
    }

    @GetMapping("/{id}")
    public KtpDto getById(@PathVariable Integer id){
        return ktpService.getKtpById(id);
    }

    @PutMapping("/{id}")
    public KtpDto update(@PathVariable Integer id,
                         @RequestBody KtpAddRequest request){
        return ktpService.updateKtp(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        ktpService.deleteKtp(id);
        return "Data berhasil dihapus";
    }
}
