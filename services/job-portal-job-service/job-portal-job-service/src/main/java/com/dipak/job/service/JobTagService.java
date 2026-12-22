package com.dipak.job.service;

import com.dipak.job.model.JobTag;
import com.dipak.job.payload.JobTagRequest;
import dto.response.JobTagResponse;

import java.util.List;

public interface JobTagService {

    JobTagResponse createTag(JobTagRequest req) throws Exception;
    List<JobTagResponse> getAllTags();
    JobTagResponse getById(Long id) throws Exception;
    JobTagResponse updateTag(Long id, JobTagRequest req) throws Exception;
    void deleteTag(Long id) throws Exception;
    JobTag getTagEntityById(Long id) throws Exception;

}
