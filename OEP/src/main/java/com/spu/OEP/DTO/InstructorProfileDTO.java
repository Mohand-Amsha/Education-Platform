package com.spu.OEP.DTO;

import com.spu.OEP.model.UserImg;
import lombok.Builder;
import lombok.Data;

import java.util.Collection;
@Builder
@Data
public class InstructorProfileDTO {
    private ShowProfileDTO showProfileDTO;
    private int followers;
    private Collection<ListCourseDTO> listCourseDTOS;
}
