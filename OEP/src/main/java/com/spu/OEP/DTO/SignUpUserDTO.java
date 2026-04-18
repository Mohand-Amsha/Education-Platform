package com.spu.OEP.DTO;

import com.spu.OEP.model.UserImg;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class SignUpUserDTO {
    private String firstName;
    private String lastName;
    private String email;
    private String firstPassword;
    private String secPassword;
    private String bio;
    private String userType;//Student,Instructor,Admi
}
