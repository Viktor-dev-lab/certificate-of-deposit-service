package com.sacombank.talent.certificate_of_deposit_service.api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CertificateOfDepositRequest {
    private String customerName;
    private Double principalAmount;
    private Double annualInterestRate;
    private Integer termInMonths;
}
