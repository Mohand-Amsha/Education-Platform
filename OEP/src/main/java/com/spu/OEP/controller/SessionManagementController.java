package com.spu.OEP.controller;

import com.spu.OEP.DTO.*;
import com.spu.OEP.service.SessionManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


@Controller
@RestController
@RequestMapping("session/management")
public class SessionManagementController {
    @Autowired
    private SessionManagementService service;
    @PutMapping("/signup")
    public ResponseEntity<SignUpResponseDTO>signUpController(@RequestBody SignUpUserDTO user){
        return ResponseEntity.ok(service.signUpService(user));
    }
    @PostMapping("/logout/{accountId}")
    public ResponseEntity<String> logOutController(@PathVariable("accountId")long accountId){
        return ResponseEntity.ok(service.logOutService(accountId));
    }
    @PostMapping("/validate/")
    public ResponseEntity<String>validateUserEmail(@RequestBody ValidateDTO validateDTO) throws NoSuchAlgorithmException {
        return ResponseEntity.ok(service.validateUserEmailService(validateDTO.getEmail()));
    }
    @PostMapping("/validate/code/")
    public ResponseEntity<String>validateCode(@RequestBody ValidateCodeDTO code){
        return ResponseEntity.ok(service.validateCodeService(code.getCode())?"success":"code mismatch");
    }
    @PostMapping("/login")
    public ResponseEntity<HashMap<String, String>> logIn(@RequestBody LogInDTO logInDTO) {
        return ResponseEntity.ok(service.logInService(logInDTO.getEmail(), logInDTO.getPassword()));
    }
    @GetMapping("/role/access")
    public ResponseEntity<Map<String, String>> roleAccessControl(@RequestParam String email) {
        try {
            RoleAccessControlDTO dto = service.roleAccessService(email);
            Map<String, String> response = new HashMap<>();
            response.put("accountId",dto.getAccountId()+"");
            response.put("userId",dto.getUserId()+"");
            response.put("email", dto.getEmail());
            response.put("role", dto.getRole());
            response.put("message", dto.getRequestMessage());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", e.getMessage()));
        }
    }



}
