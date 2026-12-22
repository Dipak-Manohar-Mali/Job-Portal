package com.dipak.job.mapper;

import com.dipak.job.model.JobSkill;
import dto.response.JobSkillResponse;

public class JobSkillMapper {

    public static JobSkillResponse toJobSkillResponse(JobSkill skill) {

        return JobSkillResponse.builder()
                .id(skill.getId())
                .name(skill.getName())
                .slug(skill.getSlug())
                .category(skill.getCategory())
                .active(skill.getActive())
                .build();
    }


}
