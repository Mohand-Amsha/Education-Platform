package com.spu.OEP.DTO;

import lombok.*;

@Data
@Builder
public class EditAccountInfoDTO {
    private String email;
    private String newEmail;
    private String firstName;
    private String lastName;
    private String bio;
}
