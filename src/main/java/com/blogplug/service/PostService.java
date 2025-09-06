package com.blogplug.service;

import com.blogplug.dao.PostDao;
import com.blogplug.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostDao postDao;

    // Create a new post
    public int createPost(Post post) {
        return postDao.createPost(post);
    }

    // Get all posts
    public List<Post> getAllPosts() {
        return postDao.getAllPosts();
    }

    // Get a post by ID
    public Optional<Post> getPostById(Long id) {
        return postDao.getPostById(id);
    }

    // Update a post
    public int updatePost(Long id, Post post) {
        return postDao.updatePost(id, post);
    }

    // Delete a post
    public int deletePost(Long id) {
        return postDao.deletePost(id);
    }
}
