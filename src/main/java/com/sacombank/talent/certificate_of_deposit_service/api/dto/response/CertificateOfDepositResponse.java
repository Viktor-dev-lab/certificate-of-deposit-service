package com.sacombank.talent.certificate_of_deposit_service.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CertificateOfDepositResponse {
    private String depositId;
    private String customerName;
    private Double principalAmount;
    private Double annualInterestRate;
    private Integer termInMonths;
    private Double interestEarned;
    private Double totalAtMaturity;
    private String status;
}
