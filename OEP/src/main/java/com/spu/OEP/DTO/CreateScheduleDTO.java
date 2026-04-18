package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Builder
@Data
public class CreateScheduleDTO {
    private long userId;
    private String title;
    private LocalDateTime beganDate;
    private LocalDateTime endDate;
    private List<String>agenda;
}
