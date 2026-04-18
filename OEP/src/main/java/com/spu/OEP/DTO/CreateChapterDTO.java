package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.sql.Time;
import java.util.ArrayList;
@Data
@Builder
public class CreateChapterDTO {
    private long courseId;
    private String title;
    private String description;
    private ArrayList<String> goals;
    private Time duration;

}
