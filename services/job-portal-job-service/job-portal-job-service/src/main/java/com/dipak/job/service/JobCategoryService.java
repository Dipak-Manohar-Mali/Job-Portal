package com.dipak.job.service;


import com.dipak.job.model.JobCategory;
import dto.request.JobCategoryRequest;
import dto.response.JobCategoryResponse;

import java.util.List;

public interface JobCategoryService {

    JobCategoryResponse createCategory (JobCategoryRequest re) throws Exception;

    List<JobCategoryResponse> getAllCategories();

    JobCategoryResponse getCategoryById(Long id) throws Exception;
    JobCategoryResponse updateCategory(Long id, JobCategoryRequest req) throws Exception;

    void deleteCategory(Long id) throws Exception;

    JobCategory getCategoryEntityById(Long id) throws Exception;


}
