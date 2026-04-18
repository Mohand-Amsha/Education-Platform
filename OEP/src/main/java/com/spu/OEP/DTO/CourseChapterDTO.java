package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.sql.Time;
import java.util.ArrayList;

@Data
@Builder
public class CourseChapterDTO {
    private long chapterId;
    private String title;
    private String description;
    private Time duration;
    private ArrayList<String> goals;
}
