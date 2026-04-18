package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
public class CourseDetailsDTO {
    private long courseId;
    private long instructorId;
    private String title;
    private String description;
    private LocalDateTime publishDate;
    private String coverUrl;
    private BigDecimal price;
    private List<String> requirements;
    private List<String> tools;
    private String category;
    private float rate;
    private int chapters;
    private String message;
}
