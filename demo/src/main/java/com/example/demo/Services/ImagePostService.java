package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.ImagePost;
import com.example.demo.Repository.ImagePostRepo;



@Service
public class ImagePostService {
    
    ImagePostRepo imagePostRepo;

    public ImagePostService(ImagePostRepo imagePostRepo) {
        this.imagePostRepo = imagePostRepo;
    }

    public List<ImagePost> getAllPosts() {
        return imagePostRepo.findAll();
    }

    public ImagePost addPost(ImagePost post) {
        return imagePostRepo.save(post);
    }


}
