

package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Users;
import com.example.demo.Services.OtpService;

@Controller
public class OtpController {

    @Autowired
    OtpService otpServ;


    @GetMapping("/")
    public String showSignupPage() {
        return "index";
    }



    @PostMapping("/register")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam long phone) {


        Users user = new Users();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);


        otpServ.registerUser(user);


        return "login";
    }




    @GetMapping("/login")
    public String showLoginPage() {

        return "login";
    }




    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password) {


        boolean res = otpServ.loginUser(email, password);


        if(res) {

            return "otp";

        } else {

            return "loginfail";
        }

    }




    @PostMapping("/verifyotp")
    public String verifyOtp(
            @RequestParam String otp) {


        boolean isCorrect = otpServ.verifyOtp(otp);


        if(isCorrect) {

            return "home";

        } else {

            return "loginfail";
        }
    }

}
