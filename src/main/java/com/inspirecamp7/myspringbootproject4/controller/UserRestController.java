package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    //Admin Role 사용자만 접근 가능
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }

    //Id(PK)로 User 조회
    @GetMapping("/{id}")
    //User Role 사용자만 접근 가능
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public UserEntity getUserById(@PathVariable Long id){
        Optional<UserEntity> optionalUser = userRepository.findById(id);
        //orElseThrow(Supplier) T get() : () -> X
        // X extends Throwable
        UserEntity user = getOrElseThrow(optionalUser);
        return user;

        //return userRepository.findById(id)
        //           .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    private static UserEntity getOrElseThrow(Optional<UserEntity> optionalUser) {
        return optionalUser.orElseThrow(
                () -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{email}/")
    public UserEntity getUserByEmail(@PathVariable String email){
        return getOrElseThrow(userRepository.findByEmail(email));
    }


    @PatchMapping("/{email}/")
    public UserEntity updateUser(@PathVariable String email,@RequestBody UserEntity userDetail){
        UserEntity userByEmail = getOrElseThrow(userRepository.findByEmail(email));
        //setter method 호출
        userByEmail.setName(userDetail.getName());
        return userRepository.save(userByEmail);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        UserEntity user = getOrElseThrow(userRepository.findById(id));
        userRepository.delete(user);
        //userRepository.deleteById(id);

        //return ResponseEntity.ok(user);
        return ResponseEntity.ok("Id = " + id + " User가 삭제 되었습니다.");
    }

    //인증없이 접근할 수 있는 메서드
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }
}
