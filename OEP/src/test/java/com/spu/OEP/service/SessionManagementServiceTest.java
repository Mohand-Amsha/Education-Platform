package com.spu.OEP.service;

import com.spu.OEP.DTO.SignUpResponseDTO;
import com.spu.OEP.DTO.SignUpUserDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class SessionManagementServiceTest {
    @Autowired
   SessionManagementService sessionManagementService;
    @Test
    void testSuccessOfSignUpServiceWithValidData (){
       SignUpResponseDTO response= sessionManagementService.signUpService(SignUpUserDTO.builder().firstName("Ahmed").
                lastName("Saleh").email("ahmedsaleh551@gmail.com").firstPassword("123Omar##").secPassword("123Omar##").userType("instructor").bio("Work for future").build());
        assertEquals ("success",response.getReqMessage());
    }
//    @Test
//    void testTheFailureOfSignUpWithInvalidPassword(){
//       HashMap<String,SignUpResponseDTO>response= sessionManagementService.signUpService(SignUpUserDTO.builder().firstName("Ali").
//                lastName("Saleh").email("alisaleh55@gmail.com").firstPassword("123Omar##").secPassword("123Omar#").userType("instructor").bio("Work for future").build());
//        assertEquals ("miss match between the first and second password",response.get("response").getReqMessage());
//    }
//    @Test
//    void testTheFailureOfSignUpWithAlreadyInUseEmail() throws NoSuchAlgorithmException {
//        String email="ahmedsaleh55@gmail.com";
//        assertEquals("the"+email+" is already exist try with another email",sessionManagementService.validateUserEmailService(email));
//    }
//
//    @Test
//    void testFailOfSignUpWithMissingData(){
//        HashMap<String,SignUpResponseDTO> response= sessionManagementService.signUpService(SignUpUserDTO.builder().
//                lastName("Mesto").email("omarmisto53@gmail.com").firstPassword("1234567890").userType("student").bio("Work for future").build());
//        assertEquals ("missing failed error",response.get("response").getReqMessage());
//    }
//    @Test
//    void testFailOfSignUpWithSortPassword(){
//       HashMap<String,SignUpResponseDTO>response= sessionManagementService.signUpService(SignUpUserDTO.builder().firstName("Omar").
//                lastName("Mesto").email("omarmisto53@gmail.com").firstPassword("Omar1##").secPassword("Omar1##").userType("student").bio("Work for future").build());
//        assertEquals ("the password is too short, it should me more than 8 charters",response.get("response").getReqMessage());
//    }
//    @Test
//    void testFailOfSignUWeakPassword(){
//        HashMap<String,SignUpResponseDTO>response= sessionManagementService.signUpService(SignUpUserDTO.builder().firstName("Omar").
//                lastName("Mesto").email("omarmisto53@gmail.com").firstPassword("12345678").secPassword("12345678").userType("student").bio("Work for future").build());
//        assertEquals ("the password is not strong enough",response.get("response").getReqMessage());
//    }

    @Test
    void testTheFailureOfLogInWithWrongUserEmail(){
        assertEquals("user not found",sessionManagementService.logInService("omar@gmail.com","123Omar##").get("response"));
    }
    @Test
    void testTheFailureOfLogInWithWrongPassword(){
        assertEquals("incorrect password",sessionManagementService.logInService("ahmedsaleh55@gmail.com","12334444").get("response"));
    }
    @Test
    void testTheSuccessOfLogInWithValidData(){
        assertEquals("user not found",sessionManagementService.logInService("ahmedsaleh5@gmail.com","1234Omar??").get("response"));
    }
    @Test
    void testTheFailureOfLogInWithBlankFields(){
        assertEquals("fail",sessionManagementService.logInService("",""));
    }
    @Test
    void testTheSuccessOfRoleAccessControl(){
        assertEquals("Instructor",sessionManagementService.roleAccessService("ahmedsaleh55@gmail.com").getRole());
    }

}