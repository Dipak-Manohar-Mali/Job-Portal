package com.dipak.job.service;

import com.dipak.job.domain.CompanyStatus;
import com.dipak.job.domain.CompanyType;
import com.dipak.job.domain.IndustryType;
import com.dipak.job.model.Company;
import dto.request.CompanyRequest;
import dto.response.CompanyResponse;

import java.util.List;

public interface CompanyService {

//    CompanyResponse createdCompany(Long ownerId, CompanyRequest req) throws Exception;

    CompanyResponse createCompany(Long ownerId, CompanyRequest req) throws Exception;

    CompanyResponse getCompanyById(Long id) throws Exception;

    CompanyResponse getMyCompany(Long ownerId) throws Exception;

    List<CompanyResponse> getAllCompanies(
            CompanyType companyType,
            IndustryType industryType,
            CompanyStatus companyStatus
    );

    CompanyResponse updateCompany(Long companyId, Long ownerId, CompanyRequest req) throws Exception;

    CompanyResponse verifyCompany(Long companyId) throws Exception;

    void deleteCompany(Long companyId,Long ownerId) throws Exception;

    CompanyResponse deactivateCompany(Long companyId) throws Exception;

    Company getCompanyEntityById(Long id) throws Exception;

}
