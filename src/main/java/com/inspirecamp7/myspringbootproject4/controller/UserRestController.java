package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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

    //User 등록
    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
//        UserEntity savedUser = userRepository.save(user);
//        return savedUser;
        return userRepository.save(user);
    }

    //User 목록조회
    @GetMapping
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }

    //Id(PK)로 User 조회
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id){
        Optional<UserEntity> optionalUser = userRepository.findById(id);
        //orElseThrow(Supplier) T get() : () -> X
        // X extends Throwable
        UserEntity user = optionalUser.orElseThrow(
                () -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
        return user;

        //return userRepository.findById(id)
        //           .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{email}/")
    public UserEntity getUserByEmail(@PathVariable String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }


    @PatchMapping("/{email}/")
    public UserEntity updateUser(@PathVariable String email,@RequestBody UserEntity userDetail){
        UserEntity userByEmail = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
        //setter method 호출
        userByEmail.setName(userDetail.getName());
        return userRepository.save(userByEmail);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
        userRepository.delete(user);
        //userRepository.deleteById(id);

        //return ResponseEntity.ok(user);
        return ResponseEntity.ok("Id = " + id + " User가 삭제 되었습니다.");
    }
}
