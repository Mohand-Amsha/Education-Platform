package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SignUpResponseDTO {
    private String reqMessage;
    private long userId;
    private String Name;
    private String role;
    private String email;

}
