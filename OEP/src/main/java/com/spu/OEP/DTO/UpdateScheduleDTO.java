package com.spu.OEP.DTO;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UpdateScheduleDTO {
    private long scheduleId;
    private String title;
    private LocalDateTime beganDate;
    private LocalDateTime endDate;
    private List<String> agenda;
}
