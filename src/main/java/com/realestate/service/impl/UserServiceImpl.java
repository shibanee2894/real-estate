package com.realestate.service.impl;

import com.realestate.entity.User;
import com.realestate.payload.UserDto;
import com.realestate.repository.UserRepository;
import com.realestate.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private JavaMailSender javaMailSender;

    public UserServiceImpl(ModelMapper modelMapper, UserRepository userRepo, JavaMailSender javaMailSender) {
        this.modelMapper = modelMapper;
        this.userRepo = userRepo;
        this.javaMailSender = javaMailSender;
    }

    public static final Map<String, String> currentUser = new HashMap<>();

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = mapToEntity(userDto);
        User save = userRepo.save(user);
        UserDto userDto1 = mapToDto(save);
        return userDto1;
    }

    @Override
    public void verifyEmail(String email) {
        User user = userRepo.findByEmail(email);
        user.setVerified(true);
        userRepo.save(user);
    }

    @Override
    public HashMap<String, String> loginUser(String email, String password) {
        User user = userRepo.findByEmailAndPassword(email, password);
        HashMap<String, String> response = new HashMap<>();
        if (user != null) {
            response.put("Status", "Login Success !!");
            currentUser.put("user", email);
        } else {
            response.put("Status", "Incorrect Email or Password !!!");
        }
        return response;
    }

    @Override
    public Map<String, String> sendOtpEmail(String email) {
        String otp = generateOtp();
        sendEmail(email, "OTP for email Verification", "Your OTP is " + otp);
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "OTP sent successfully !");
        return response;
    }

    private String generateOtp() {
        return String.format("%06d", new java.util.Random().nextInt(1000000));
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sshibanee000@gmail.com");
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        javaMailSender.send(message);
    }

    private UserDto mapToDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }

    private User mapToEntity(UserDto userDto) {
        return modelMapper.map(userDto, User.class);
    }
}
