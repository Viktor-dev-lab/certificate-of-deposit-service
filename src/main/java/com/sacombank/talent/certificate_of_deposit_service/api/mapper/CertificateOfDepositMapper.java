package com.sacombank.talent.certificate_of_deposit_service.api.mapper;

import com.sacombank.talent.certificate_of_deposit_service.api.dto.request.CertificateOfDepositRequest;
import com.sacombank.talent.certificate_of_deposit_service.api.dto.response.CertificateOfDepositResponse;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CertificateOfDepositMapper {
    public CertificateOfDepositResponse toResponse(CertificateOfDepositRequest request) {
        if (request == null) {
            return null;
        }

        if (request.getPrincipalAmount() == null || request.getAnnualInterestRate() == null || request.getTermInMonths() == null) {
            throw new IllegalArgumentException("Required fields must not be null");
        }

        double interest = request.getPrincipalAmount() * (request.getAnnualInterestRate() / 100)
                * (request.getTermInMonths() / 12.0);
        double total = request.getPrincipalAmount() + interest;

        CertificateOfDepositResponse response = new CertificateOfDepositResponse();

        response.setDepositId("CD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        response.setCustomerName(request.getCustomerName());
        response.setPrincipalAmount(request.getPrincipalAmount());
        response.setTermInMonths(request.getTermInMonths());
        response.setInterestEarned(interest);
        response.setTotalAtMaturity(total);
        response.setStatus("ACTIVE");

        return response;
    }
}
