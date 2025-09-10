package com.blogplug.dao;

import com.blogplug.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PostDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // RowMapper for mapping SQL result to Post object
    private static final RowMapper<Post> POST_ROW_MAPPER = (rs, rowNum) -> {
        Post post = new Post();
        post.setId(rs.getLong("id"));
        post.setTitle(rs.getString("title"));
        post.setContent(rs.getString("content"));
        post.setUserId(rs.getLong("user_id"));
        post.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        post.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
        return post;
    };

    // Create a new post
    public int createPost(Post post) {
        String sql = "INSERT INTO posts (title, content, user_id) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, post.getTitle(), post.getContent(), post.getUserId());
    }

    // Get all posts
    public List<Post> getAllPosts() {
        String sql = "SELECT * FROM posts";
        return jdbcTemplate.query(sql, POST_ROW_MAPPER);
    }

    // Get post by ID
    public Optional<Post> getPostById(Long id) {
        String sql = "SELECT * FROM posts WHERE id = ?";
        List<Post> posts = jdbcTemplate.query(sql, POST_ROW_MAPPER, id);
        return posts.isEmpty() ? Optional.empty() : Optional.of(posts.get(0));
    }

    // Update a post
    public int updatePost(Long id, Post post) {
        String sql = "UPDATE posts SET title = ?, content = ?, user_id = ? WHERE id = ?";
        return jdbcTemplate.update(sql, post.getTitle(), post.getContent(), post.getUserId(), id);
    }

    // Delete a post
    public int deletePost(Long id) {
        String sql = "DELETE FROM posts WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
