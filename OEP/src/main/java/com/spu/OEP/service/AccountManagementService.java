package com.spu.OEP.service;


import com.spu.OEP.DTO.*;
import com.spu.OEP.model.Account;
import com.spu.OEP.model.User;
import com.spu.OEP.model.UserImg;
import com.spu.OEP.repository.AccountRepo;
import com.spu.OEP.repository.UserImgRepo;
import com.spu.OEP.repository.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.Map;

@Service
public class AccountManagementService {
    @Autowired
    private AccountRepo accountRepo;
    @Autowired
    private UserImgRepo userImgRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ICloudStorage iCloudStorage;
    private final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
    private boolean checkPasswordStrength(String password){
        String passwordPattern="^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&_-])[A-Za-z\\d@$!%*#?&_-]{8,}$";//at least one char or one number or on spacial char
        return password.matches(passwordPattern);
    }
    @Transactional
    public String deleteAccountService(DeleteAccountDTO deleteAccountDTO){
        if (deleteAccountDTO == null ||
                deleteAccountDTO.getEmail() == null ||
                deleteAccountDTO.getPassword() == null) {
            return "Invalid input";
        }
        Account account =accountRepo.findByEmail(deleteAccountDTO.getEmail());
        if (account.getEmail().equals(deleteAccountDTO.getEmail()) && passwordEncoder.matches(deleteAccountDTO.getPassword(), account.getPassword())){
            userRepo.deleteByAccountEmail(deleteAccountDTO.getEmail());
            return "success";
        }
        else
            return "incorrect password or email";
    }
    @Transactional
    public String editPasswordService(EditPasswordDTO editPasswordDTO){
        if(editPasswordDTO==null||
                editPasswordDTO.getEmail()==null||
                editPasswordDTO.getOldPassword()==null||
                editPasswordDTO.getNewPassword()==null){
            return "Invalid input";
        }
      Account account=accountRepo.findByEmail(editPasswordDTO.getEmail());
        if (account!=null){
            if (!passwordEncoder.matches(editPasswordDTO.getOldPassword(),account.getPassword())){
                return "wrong password";
            }
            if (editPasswordDTO.getNewPassword().length()<8||!(checkPasswordStrength(editPasswordDTO.getNewPassword()))){
                return "week password";
            }
            account.setPassword(passwordEncoder.encode(editPasswordDTO.getNewPassword()));
            accountRepo.save(account);
//            accountRepo.updateAccountPassword(account.getAccountId(),passwordEncoder.encode(editPasswordDTO.getNewPassword()));
            return "success";
        }else
            return "account not found";

    }
    @Transactional
    public String uploadImgService(UploadImgDTO uploadImgDTO) throws IOException {
        if(uploadImgDTO==null||uploadImgDTO.getUploadedImg().isEmpty()||uploadImgDTO.getUploadedImg().getContentType()==null||uploadImgDTO.getAccountId()<=0){
            return "Invalid Input";
        }
        if (uploadImgDTO.getUploadedImg().getSize()> 5 * 1024 * 1024) {
            return "Image size exceeds the maximum limit of 5MB.";
        }
        User user =userRepo.findByAccountAccountId(uploadImgDTO.getAccountId());
        if (user ==null) return "user not found";
        Map<String,String> response= iCloudStorage.uploadFile(uploadImgDTO.getUploadedImg());
        if (response.get("publicId")!=null&&response.get("url")!=null){
            UserImg userImg=new UserImg();
            userImg.setContentType(uploadImgDTO.getUploadedImg().getContentType());
            userImg.setSize(uploadImgDTO.getUploadedImg().getSize());
            userImg.setImageUrl(response.get("url"));
            userImg.setPublicId(response.get("publicId"));
            user.setUserImg(userImg);
            userRepo.save(user);
//            userRepo.updateByAccountAccountId(user.getAccount().getAccountId(),response.get("publicId"),response.get("url"));
            return response.get("url");
        }
        else
            return  "failed to upload cover";
    }
    @Transactional
    public EditAccountInfoDTO editAccountInfoService(EditAccountInfoDTO editAccountInfoDTO) throws Exception {
        try {
            User user=userRepo.findByAccountEmail(editAccountInfoDTO.getEmail()).orElse(null);
            if (user!=null){
                user.setFirstName(editAccountInfoDTO.getFirstName());
                user.setLastName(editAccountInfoDTO.getLastName());
                user.getAccount().setEmail(editAccountInfoDTO.getEmail());
                user.getAccount().setBio(editAccountInfoDTO.getBio());
                userRepo.save(user);
                return EditAccountInfoDTO.builder()
                        .newEmail(user.getAccount().getEmail())
                        .bio(user.getAccount().getBio())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .build();
            }
            return EditAccountInfoDTO.builder().build();
        }catch (Exception e){
            throw new Exception("CRUD Error"+e.getMessage());
        }
    }
    public  ShowProfileDTO getProfileService(long accountId) {
        if(accountId<= 0){
            return new ShowProfileDTO();
        }
        if (!accountRepo.existsById(accountId)){
            return new ShowProfileDTO();
        }
        try {
           User user= userRepo.findByAccountAccountId(accountId);
           if (user!=null) {
               return ShowProfileDTO.builder().email(user.getAccount().getEmail()).
                       firstName(user.getFirstName()).lastName(user.getLastName()).
                       bio(user.getAccount().getBio()).userImg(user.getUserImg()).build();
           }
           else
               return new ShowProfileDTO();
        }catch (Exception e){
            return new ShowProfileDTO();
        }
    }//rating issue
    public String activateAccountService(long accountId) {
        if(accountId<=0||!accountRepo.existsById(accountId)){
            return "Invalid account";
        }
        accountRepo.updateByStatus(accountId,true);
        return "success";
    }
    public String deActivateAccountService(long accountId) {
        if(accountId<=0||!accountRepo.existsById(accountId)){
            return "Invalid account";
        }
        accountRepo.updateByStatus(accountId,false);
        return "success";
    }
    public User loadUserByEmail(String email){
        return userRepo.findByAccountEmail(email).orElseThrow(()->new EntityNotFoundException("User Not found"));
    }
    public String deleteProfileImage(long accountId) throws Exception {
        User user=userRepo.findByAccountAccountId(accountId);
        if (user==null){
            return "user not found";
        }
        String imagePublicId=null;
        if (user.getUserImg()!=null){
             imagePublicId=user.getUserImg().getPublicId();
        }
        if (imagePublicId!=null){
            iCloudStorage.deleteFile(imagePublicId,"image");
            long imageId= user.getUserImg().getImgId();
            user.setUserImg(null);
            userRepo.save(user);
            userImgRepo.deleteById(imageId);
            return "success";
        }
        return "fail no image found";
    }
}
