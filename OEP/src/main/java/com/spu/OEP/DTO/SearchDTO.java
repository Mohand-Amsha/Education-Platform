package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Builder
@Data
public class SearchDTO {
    private String title;
    private String category;
    private String level;
    private LocalDateTime dateTime;
}
