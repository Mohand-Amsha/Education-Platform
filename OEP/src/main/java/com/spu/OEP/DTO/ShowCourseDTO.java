package com.spu.OEP.DTO;

import com.spu.OEP.model.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShowCourseDTO {
    private long courseId;
    private String title;
    private String description;
    private LocalDateTime publishDate;
    private DisplayRateDTO courseRate;
    private long instructorId;
    private String instructorFullName;
    private String instructorImageUrl;
    private CourseLevels level;
    private String category;
    private List<String> tools;
    private List<String> requirements;
    private long playListId;
    private String coverUrl;
    private String coverPublicId;
    private String requestMessage;

}
