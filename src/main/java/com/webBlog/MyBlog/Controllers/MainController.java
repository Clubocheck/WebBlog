package com.webBlog.MyBlog.Controllers;

import com.webBlog.MyBlog.Models.Post;
import com.webBlog.MyBlog.Repo.PostRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    private final PostRepository postRepository;

    public MainController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        Iterable<Post> posts = postRepository.findAll();
        model.addAttribute("posts", posts);
        return "home";
    }

    @GetMapping("/profile")
    public String profile(Model model){
        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String login = auth.getName();

        model.addAttribute("name", login);

        return "profile";
    }





}