package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class ListCourseDTO {
    private long courseId;
    private String title;
    private String category;
    private String description;
    private String level;
    private String coverUrl;
    private double rate;
    private LocalDateTime publishDate;
    private String message;
    private int chapters;


}
