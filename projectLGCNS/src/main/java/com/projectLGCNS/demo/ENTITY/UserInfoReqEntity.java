package com.projectLGCNS.demo.ENTITY;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity //DB의 표의 형태로 변환하여 사용
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class UserInfoReqEntity {
    @Id
    private String id;
    @Column
    private String pw;
}
