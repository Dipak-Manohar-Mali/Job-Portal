package com.dipak.job.service;

import com.dipak.job.domain.CompanyStatus;
import com.dipak.job.domain.CompanyType;
import com.dipak.job.domain.IndustryType;
import com.dipak.job.model.Company;
import dto.request.CompanyRequest;
import dto.response.CompanyResponse;

import java.util.List;

public interface CompanyService {

    CompanyResponse createdCompany(Long ownerId, CompanyRequest req);

    CompanyResponse createCompany(Long ownerId, CompanyRequest req);

    CompanyResponse getCompanyById(Long id) throws Exception;

    CompanyResponse getMyCompany(Long ownerId);

    List<CompanyResponse> getAllCompanies(
            CompanyType companyType,
            IndustryType industryType,
            CompanyStatus companyStatus
    );

    CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest req);

    CompanyResponse verifyCompany(Long companyId);

    void deleteCompany(Long companyId);

    CompanyResponse deactivateCompany(Long companyId);

    Company getCompanyEntityById(Long id);

}
