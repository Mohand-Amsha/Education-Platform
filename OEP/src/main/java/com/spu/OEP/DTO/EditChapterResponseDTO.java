package com.spu.OEP.DTO;

import com.spu.OEP.model.ChapterSession;
import lombok.Builder;
import lombok.Data;


import java.sql.Time;
import java.util.ArrayList;
@Data
@Builder
public class EditChapterResponseDTO {
    private long chapterId;
    private String title;
    private String description;
    private ArrayList<String> goals;
    private Time duration;
    private String coverUrl;
    private String coverPublicId;
    private ChapterSession chapterSession;
    private String message;
}
