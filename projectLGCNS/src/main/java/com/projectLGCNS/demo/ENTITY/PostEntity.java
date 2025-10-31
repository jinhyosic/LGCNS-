package com.projectLGCNS.demo.ENTITY;

import jakarta.persistence.*;
import lombok.*;

@Entity //DB의 표의 형태로 변환하여 사용
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class PostEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String title;
    @Column
    private String content;
}
