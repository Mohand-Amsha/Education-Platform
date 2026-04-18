package com.spu.OEP.service;


import com.spu.OEP.DTO.RoleAccessControlDTO;
import com.spu.OEP.DTO.SignUpResponseDTO;
import com.spu.OEP.DTO.SignUpUserDTO;
import com.spu.OEP.SecurityConfig.JwtService;
import com.spu.OEP.model.*;
import com.spu.OEP.repository.RegistrationSecretKeyRepo;
import com.spu.OEP.repository.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HashMap;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
@Service
public class SessionManagementService
{
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private RegistrationSecretKeyRepo registrationSecretKeyRepo;
    @Autowired
    private JavaMailSender javaMailSender;

    private boolean checkPasswordStrength(String password){
        String passwordPattern="^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&_-])[A-Za-z\\d@$!%*#?&_-]{8,}$";//at least one char or one number or on spacial char
        return password.matches(passwordPattern);
    }
    public  SignUpResponseDTO signUpService(SignUpUserDTO userDTO){
        HashMap<String,SignUpResponseDTO>response=new HashMap<>();
        if(userDTO.getFirstName()==null||userDTO.getLastName()==null||userDTO.getEmail()==null||userDTO.getFirstPassword()==null||userDTO.getSecPassword()==null){
             return SignUpResponseDTO.builder().reqMessage("missing failed error").build();
        }
        if (userDTO.getFirstPassword().length()<8){
           return SignUpResponseDTO.builder().reqMessage("the password is too short, it should me more than 8 charters").build();
        }
        if (!userDTO.getFirstPassword().equals(userDTO.getSecPassword())){
           return SignUpResponseDTO.builder().reqMessage("miss match between the first and second password").build();
        }
        if (!checkPasswordStrength(userDTO.getFirstPassword())){
           return SignUpResponseDTO.builder().reqMessage("the password is not strong enough").build();
        }
        if (userRepo.existsByAccountEmail(userDTO.getEmail())){
            return SignUpResponseDTO.builder().reqMessage("this email is already in user").build();
        }
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
        String encodedPassword= passwordEncoder.encode(userDTO.getFirstPassword());
        try {
            User user=userFactory(userDTO);
            user.setFirstName(userDTO.getFirstName());
            user.setLastName(userDTO.getLastName());
            user.setAccount(Account.builder().email(userDTO.getEmail()).password(encodedPassword).bio(userDTO.getBio()).status(true).build());
            User savedUser= userRepo.save(user);
            return SignUpResponseDTO.builder().Name(savedUser.getFirstName())
                    .userId(savedUser.getAccount().getAccountId())
                            .role(savedUser.getRole().name())
                            .reqMessage("success").email(savedUser.getAccount().getEmail())
                    .build();

        }catch (Exception e){
           return SignUpResponseDTO.builder().reqMessage( "Error while saving the user"+ e.getMessage()).build();
        }

    }
    private User userFactory(SignUpUserDTO userDTO) {
        if(userDTO.getUserType().equalsIgnoreCase("student")){
            Student student=new Student();
            student.setRole(Role.Student);
            return student;
        }
        if (userDTO.getUserType().equalsIgnoreCase("instructor")){
            Instructor instructor=new Instructor();
            instructor.setRole(Role.Instructor);
            return instructor;
        }
        if (userDTO.getUserType().equalsIgnoreCase("admin")){
            Admin admin=new Admin();
            admin.setRole(Role.Admin);
            return new  Admin();
        }
        throw new  IllegalArgumentException("Invalid user type");
    }
    public boolean validateCodeService(String code){
        if (!code.isEmpty()) return registrationSecretKeyRepo.existsBySecretKey(code);
        return false;
    }
    public String sendCodeViaEmail(String to,String secretKey){
        SimpleMailMessage mailMessage=new SimpleMailMessage();
        mailMessage.setFrom("omarmisto53@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Course Camp Registration");
        String invitationMessage="Hi! "+to+" we are happy that you have requisted to join our community via"+to+
                " you can use this code to complete signup process: "+secretKey+" ";

        mailMessage.setText(invitationMessage);
        javaMailSender.send(mailMessage);
        return "success";
    }
    public String validateUserEmailService(String email) throws NoSuchAlgorithmException {
        if (email.isEmpty()) return "missing email failed";
        if(userRepo.existsByAccountEmail(email)){ return "the"+email+" is already exist try with another email";}
        //todo add check for email format
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128);
            SecretKey originalKey = keyGenerator.generateKey();
            RegistrationSecretKey registrationSecretKey= RegistrationSecretKey.builder().
                    secretKey(String.valueOf(originalKey).substring(31)).generationDate(LocalDateTime.now()).ownerEmail(email).build();
            registrationSecretKeyRepo.save(registrationSecretKey);
          return sendCodeViaEmail(email,registrationSecretKey.getSecretKey());

    }
    public HashMap<String, String> logInService(@NonNull String email, @NonNull String password) {
        User user= userRepo.findByAccountEmail(email).orElse(null);
        PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
        HashMap<String,String> response=new HashMap<>();
        if (user==null){
            response.put("response","user not found");
            return response;
        }
        if (passwordEncoder.matches(password,user.getPassword())) {
            user.getAccount().setLogStatus(true);
            userRepo.save(user);
            response.put("response",jwtService.generateToken(user.getAccount().getEmail()));
            return response;
        }
        response.put("response","incorrect password");
        return response;

    }
    public RoleAccessControlDTO roleAccessService(@NonNull String email) {
        if (email.isEmpty()){
            return RoleAccessControlDTO.builder().requestMessage("missing email").build();
        }
        RoleAccessControlDTO roleAccessControlDTO= userRepo.findByAccountEmail(email)
                .map(user -> RoleAccessControlDTO.builder().accountId(user.getAccount().getAccountId())
                        .role(user.getRole().name())
                        .userId(user.getUserId())
                        .email(user.getAccount().getEmail())
                        .requestMessage("success")
                        .build())
                .orElse(RoleAccessControlDTO.builder().requestMessage("user not found").build());
        System.out.print("this is the account Id .........................>>>>>>>>>>>>");
        System.out.print(roleAccessControlDTO.getAccountId());
        return roleAccessControlDTO;
    }

    public String logOutService(long accountId) {
        User user = userRepo.findByAccountAccountId(accountId);
        if (user==null){
            return "account not found";
        }
        if(user.getAccount().isLogStatus()){
             user.getAccount().setLogStatus(false);
            userRepo.save(user);
            return "success";
        }
        return "fail";

    }
}
