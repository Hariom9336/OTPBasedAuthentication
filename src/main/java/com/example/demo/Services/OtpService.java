
package com.example.demo.Services;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.UserOtp;
import com.example.demo.Entity.Users;
import com.example.demo.Repository.UserOtpRepository;
import com.example.demo.Repository.UsersRepository;


@Service
public class OtpService {

    @Autowired
    UsersRepository userRepo;


    @Autowired
    JavaMailSender mailSender;


    @Autowired
    UserOtpRepository userOtpRepo;



    // Register User
    public void registerUser(Users user) {

        userRepo.save(user);

    }




    // Login User and Send OTP
    public boolean loginUser(String emailid, String password) {


        Users user = userRepo.findByEmail(emailid);


        if(user == null) {

            return false;
        }



        if(!user.getPassword().equals(password)) {

            return false;
        }



        // Generate 6 digit OTP
        int otpNumber = new Random().nextInt(100000, 1000000);

        String otp = String.valueOf(otpNumber);



        // Save OTP in Database
        UserOtp userotp = new UserOtp();

        userotp.setOtp(otp);

        userotp.setUserId(user.getId());

        userOtpRepo.save(userotp);




        // Send OTP Email
        SimpleMailMessage message = new SimpleMailMessage();


        message.setTo(emailid);

        message.setSubject("Your OTP Code");

        message.setText("Your OTP code is: " + otp);



        mailSender.send(message);



        return true;

    }





    // Verify OTP
    public boolean verifyOtp(String otp) {


        UserOtp userotp = userOtpRepo.findByOtp(otp);


        if(userotp == null) {

            return false;

        }
        else {

            return true;

        }

    }

}
