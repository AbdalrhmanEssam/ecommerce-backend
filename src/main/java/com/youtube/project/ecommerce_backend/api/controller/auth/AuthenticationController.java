package com.youtube.project.ecommerce_backend.api.controller.auth;

import com.youtube.project.ecommerce_backend.api.model.LoginBody;
import com.youtube.project.ecommerce_backend.api.model.LoginResponse;
import com.youtube.project.ecommerce_backend.api.model.PasswordResetBody;
import com.youtube.project.ecommerce_backend.api.model.RegistrationBody;
import com.youtube.project.ecommerce_backend.exception.EmailFailureException;
import com.youtube.project.ecommerce_backend.exception.EmailNotFoundException;
import com.youtube.project.ecommerce_backend.exception.UserAlreadyExistsException;
import com.youtube.project.ecommerce_backend.exception.UserNotVerifiedException;
import com.youtube.project.ecommerce_backend.model.LocalUser;
import com.youtube.project.ecommerce_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    @Autowired
    private UserService userService; //dependency injection

    @PostMapping("/register")
    public ResponseEntity registerUser(@Valid @RequestBody RegistrationBody registrationBody){
        try {
            userService.registerUser(registrationBody);
            return ResponseEntity.ok().build();
        }
        catch (UserAlreadyExistsException ex){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (EmailFailureException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody LoginBody loginBody){
        String jwt;
        try {
            jwt = userService.loginUser(loginBody);
        } catch (UserNotVerifiedException ex) {
            LoginResponse response = new LoginResponse();
            response.setSuccess(false);
            String  reason = "User not verified";
            if(ex.isNewEmailSent()){
                reason+=", New email sent";
            }
            response.setFailureReason(reason);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
        } catch (EmailFailureException ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        if(jwt == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        LoginResponse response = new LoginResponse();
        response.setJwt(jwt);
        response.setSuccess(true);
        return ResponseEntity.ok(response);

    }
    @PostMapping("/verify")
    public ResponseEntity verifyEmail(@RequestParam String token){
        if(userService.verifyUser(token))
            return ResponseEntity.ok().build();
        return ResponseEntity.status(HttpStatus.CONFLICT).build();

    }
    @GetMapping("/me")
    public LocalUser getLoggedUserProfile(@AuthenticationPrincipal LocalUser user) {
        return user;
     }

     @PostMapping("forgot")
    public ResponseEntity forgotPassword(@RequestParam String email) {
         try {
             userService.forgetPassword(email);
             return ResponseEntity.ok().build();
         } catch (EmailNotFoundException ex) {
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
         } catch (EmailFailureException ex) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
         }
     }
     @PostMapping("reset")
    public ResponseEntity resetPassword(@Valid PasswordResetBody
                                        passwordResetBody) {
            userService.resetPassword(passwordResetBody);
            return ResponseEntity.ok().build();
     }
}


