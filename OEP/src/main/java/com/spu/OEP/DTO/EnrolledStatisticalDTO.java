package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Builder
@Data
public class EnrolledStatisticalDTO {
    private long enrolmentId;
    private LocalDateTime enrolmentDate;
    private List<Integer> students;
    private long courseId;
}
