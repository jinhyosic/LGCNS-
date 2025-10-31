package com.projectLGCNS.demo.api;

import com.projectLGCNS.demo.DTO.UserInfoReqDTO;
import com.projectLGCNS.demo.ENTITY.UserInfoReqEntity;
import com.projectLGCNS.demo.repository.UserRepository;
import com.projectLGCNS.demo.security.JwtUtil;
import com.projectLGCNS.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class UserInfoController {
    @Autowired
    UserService userService;

    @PostMapping("/login")
    public ResponseEntity<String> login(UserInfoReqDTO userInfoReqDTO) {

        UserInfoReqEntity loginReq = userInfoReqDTO.toEntity();


        if (userService.login(loginReq)) {
            //로그인 성공 -> 토큰 생성
            String token = JwtUtil.generateToken(userInfoReqDTO.getId());
            System.out.println(userInfoReqDTO.getId() + "//" + userInfoReqDTO.getPw());
            return ResponseEntity.status(HttpStatus.FOUND)
                    .header("Location", "/list")
                    .build();
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("로그인 실패");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(UserInfoReqDTO userInfoReqDTO){

        UserInfoReqEntity signUpUserInfo = userInfoReqDTO.toEntity();
        boolean existUser = userService.signup(signUpUserInfo);
        if (!existUser) {
            //가입성공
            return ResponseEntity.status(HttpStatus.FOUND)  // 302 리다이렉트
                    .header("Location", "/login")
                    .build();
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("중복된 ID 입니다.");
        }
    }
}
