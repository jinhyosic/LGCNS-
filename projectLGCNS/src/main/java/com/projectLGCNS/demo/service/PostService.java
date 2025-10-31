package com.projectLGCNS.demo.service;

import com.projectLGCNS.demo.ENTITY.PostEntity;
import com.projectLGCNS.demo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

@Service
public class PostService {

    @Autowired
    PostRepository postRepository;


    public void createPost(PostEntity postEntity){
        postRepository.save(postEntity);

    }

    public ArrayList<PostEntity> getList(){
        return (ArrayList<PostEntity>)postRepository.findAll();
    }

    public PostEntity getPost(String id){
        return postRepository.findById(id).orElse(null);
    }
}
