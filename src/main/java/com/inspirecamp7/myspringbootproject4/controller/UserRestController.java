package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {
    private final UserRepository userRepository;

    //Constructor Injection
//    public UserRestController(UserRepository userRepository) {
//        System.out.println("UserRepository 구현클래스명 = " + userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
//        UserEntity savedUser = userRepository.save(user);
//        return savedUser;
        return userRepository.save(user);
    }

    @GetMapping
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }
}
