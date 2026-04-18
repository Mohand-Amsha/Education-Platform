package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UploadSessionResponseDTO {
    private long sessionId;
    private long chapterId;
    private String url;
    private String publicId;
    private String message;
}
