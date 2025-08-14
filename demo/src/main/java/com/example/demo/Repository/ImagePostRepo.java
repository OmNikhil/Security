package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.ImagePost;
@Repository
public interface ImagePostRepo extends JpaRepository<ImagePost ,Long> {
    
}
