package com.spu.OEP.DTO;

import com.spu.OEP.model.CourseLevels;
import lombok.Builder;
import lombok.Data;

import java.util.List;
@Builder
@Data
public class UpdateCourseResponseDTO {
    private long courseId;
    private String title;
    private String description;
    private CourseLevels level;
    private String category;
    private List<String> requirements;
    private List<String> tools;
    private String message;
}
