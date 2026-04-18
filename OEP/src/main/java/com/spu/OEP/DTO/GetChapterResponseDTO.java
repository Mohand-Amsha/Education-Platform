package com.spu.OEP.DTO;

import com.spu.OEP.model.ChapterSession;
import lombok.Builder;
import lombok.Data;

import java.sql.Time;
import java.util.ArrayList;
@Data
@Builder
public class GetChapterResponseDTO {
    private long chapterId;
    private String title;
    private String description;
    private Time duration;
    private ArrayList<String> goals;
    private String coverURL;
    private ChapterSession chapterSession;
    private String message;
}
