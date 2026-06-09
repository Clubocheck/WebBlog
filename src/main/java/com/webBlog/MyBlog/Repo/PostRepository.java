package com.webBlog.MyBlog.Repo;

import com.webBlog.MyBlog.Models.Post;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PostRepository extends CrudRepository<Post, Long> {

    List<Post> findPostsByAutor (String login);
}
