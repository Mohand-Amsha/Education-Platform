package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ChapterSession {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long courseSessionId;
    private String contentType;
    private String URL;
    private String publicId;
    private long size;

}
