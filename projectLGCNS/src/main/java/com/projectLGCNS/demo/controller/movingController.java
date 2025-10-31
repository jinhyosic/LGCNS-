package com.projectLGCNS.demo.controller;

import com.projectLGCNS.demo.ENTITY.PostEntity;
import com.projectLGCNS.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class movingController {

    @Autowired
    PostService postService;

    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/signup")
    public String signupPage(){
        return "signup";
    }

    @GetMapping("/list")
    public String listPage(Model model){
        ArrayList<PostEntity> postList = postService.getList();

        System.out.println("리스트"+postList);
        model.addAttribute("posts", postList);
        return "list";
    }

    @GetMapping("/post/{id}")
    public String detail(Model model, @RequestParam String id){
        PostEntity post = postService.getPost(id);

        System.out.println("포스트"+post);
        model.addAttribute("post", post);
        return "postDetail";
    }

    @GetMapping("/new")
    public String newListPage(){
        return "new";
    }
}
