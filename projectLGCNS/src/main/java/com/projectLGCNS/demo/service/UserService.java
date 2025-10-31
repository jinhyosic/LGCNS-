package com.projectLGCNS.demo.service;

import com.projectLGCNS.demo.ENTITY.UserInfoReqEntity;
import com.projectLGCNS.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public boolean login(UserInfoReqEntity userInfoReqEntity){

        UserInfoReqEntity loginReq = userRepository.findById(userInfoReqEntity.getId()).orElse(null);
        String reqPW = userInfoReqEntity.getPw();
        if(loginReq.getPw().equals(reqPW)){
            System.out.println("로그인성공");
            return true;
        }else{
            System.out.println("패스워드틀림");
            return false;
        }



    }

    public boolean signup(UserInfoReqEntity userInfoReqEntity){

        UserInfoReqEntity existUser = userRepository.findById(userInfoReqEntity.getId()).orElse(null);
        if(null != existUser){
            return true;
        }

        userRepository.save(userInfoReqEntity); //가입처리

        return false;
    }
}
