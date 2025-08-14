package com.example.demo.Api;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.ImagePost;
import com.example.demo.Services.ImagePostService;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class ImagePostApi {
  
    ImagePostService Service;

    public ImagePostApi(ImagePostService Service) {
        this.Service = Service;
    }

    // Define your endpoints here, for example:
    @GetMapping("/posts")
    public List<ImagePost> getAllPosts() {
        return Service.getAllPosts();
    }

    @PostMapping("/posts")
    public ImagePost createPost(@RequestBody ImagePost post) {
        return Service.addPost(post);
    }
    // Add more endpoints as needed
    // For example, you can add methods to update or delete posts
}
