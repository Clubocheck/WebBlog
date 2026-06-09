package com.webBlog.MyBlog.Repo;

import com.webBlog.MyBlog.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByLogin(String login);
}
