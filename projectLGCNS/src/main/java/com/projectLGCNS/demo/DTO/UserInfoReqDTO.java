package com.projectLGCNS.demo.DTO;

import com.projectLGCNS.demo.ENTITY.UserInfoReqEntity;
import lombok.*;

@AllArgsConstructor
@ToString
@Getter
public class UserInfoReqDTO {
    private String id;
    private String pw;


    public UserInfoReqEntity toEntity() {

        return new UserInfoReqEntity(id, pw);
    }
}
