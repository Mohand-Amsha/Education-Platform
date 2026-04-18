package com.spu.OEP.DTO;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class CreateScheduleResponse {
    private long instructorId;
    private long scheduleId;
    private String title;
    private LocalDateTime duration;
    private LocalDateTime beganDate;
    private LocalDateTime endDate;
    private List<String>agenda;
    private String message;
}
