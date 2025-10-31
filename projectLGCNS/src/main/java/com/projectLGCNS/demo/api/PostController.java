package com.projectLGCNS.demo.api;

import com.projectLGCNS.demo.DTO.PostDTO;
import com.projectLGCNS.demo.ENTITY.PostEntity;
import com.projectLGCNS.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {

    @Autowired
    PostService postService;

    @PostMapping("/post/create")
    public String createPost(PostDTO postDTO){
        PostEntity postEntity = postDTO.toEntity();
        postService.createPost(postEntity);

        return "redirect:/list";

    }

}
