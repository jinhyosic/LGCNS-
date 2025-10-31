package com.projectLGCNS.demo.DTO;

import com.projectLGCNS.demo.ENTITY.PostEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
public class PostDTO {

    private Long id;
    private String title;
    private String content;

    public PostEntity toEntity() {

        return new PostEntity(id, title, content);
    }
}
