package com.spu.OEP.DTO;

import com.spu.OEP.model.CourseLevels;
import com.spu.OEP.model.CourseRequirements;
import com.spu.OEP.model.CourseTools;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Data
@Builder
public class DeleteCourseResponseDTO {
    private long instructorId;
    private long courseId;
    private String title;
    private String description;
    private CourseLevels level;
    private String category;
    private String message;
}
