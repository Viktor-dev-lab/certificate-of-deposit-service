package com.sacombank.talent.certificate_of_deposit_service.api.controller;

import com.sacombank.talent.certificate_of_deposit_service.api.dto.request.CertificateOfDepositRequest;
import com.sacombank.talent.certificate_of_deposit_service.api.dto.response.CertificateOfDepositResponse;
import com.sacombank.talent.certificate_of_deposit_service.api.mapper.CertificateOfDepositMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/certificates-of-deposit")
public class CertificateOfDepositController {

    private final CertificateOfDepositMapper cdMapper;

    // Dependency Injection qua Constructor chuẩn chỉnh
    public CertificateOfDepositController(CertificateOfDepositMapper cdMapper) {
        this.cdMapper = cdMapper;
    }

    @PostMapping
    public ResponseEntity<CertificateOfDepositResponse> createCertificate(
            @RequestBody CertificateOfDepositRequest request) {

        CertificateOfDepositResponse response = cdMapper.toResponse(request);
        return ResponseEntity.ok(response);
    }
}