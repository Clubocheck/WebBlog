package com.webBlog.MyBlog.Controllers;

import com.webBlog.MyBlog.Models.Post;
import com.webBlog.MyBlog.Repo.PostRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Optional;

@Controller
public class BlogController {
    private final PostRepository postRepository;

    public BlogController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @GetMapping("/blog-main")
    public String blogMain(Model model) {
        String login = getCurrentUserLogin();
        Iterable<Post> posts = postRepository.findPostsByAutor(login);
        model.addAttribute("posts", posts);
        return "blog-main";
    }

    @GetMapping("/blog-main/add")
    public String about(Model model) {
        return "blog-add";
    }

    @PostMapping("/blog-main/add")
    public String blogPostAdd(@RequestParam String title, @RequestParam String anons, @RequestParam String full_text, Model model){
        String login = getCurrentUserLogin();
        Post post = new Post(title, anons, full_text, login);
        postRepository.save(post);
        return "redirect:/blog-main";
    }

    @GetMapping("/blog-main/{id}")
    public String blogDetails(@PathVariable(value = "id") long postId, Model model) {
        Optional<Post> post = postRepository.findById(postId);
        if (post.isEmpty())
            return "home";
        model.addAttribute("post", post.get());
        return "blog-details";
    }

    @GetMapping("/blog-main/{id}/edit")
    public String blogEdit(@PathVariable(value = "id") long postId, Model model) {
        Post post = postRepository.findById(postId).orElseThrow();
        String login = getCurrentUserLogin();
        if (post.getAutor() != login)
            return "home";
        model.addAttribute("post", post);
        return "blog-edit";
    }

    @PostMapping("/blog-main/{id}/edit")
    public String blogPostUpdate(@PathVariable(value = "id") long postId, @RequestParam String title, @RequestParam String anons, @RequestParam String full_text, Model model){
        Post post = postRepository.findById(postId).orElseThrow();
        String login = getCurrentUserLogin();
        if (post.getAutor() != login)
            return "home";
        post.setTitle(title);
        post.setAnons(anons);
        post.setFullText(full_text);

        postRepository.save(post);
        return "redirect:/blog-main";
    }

    @PostMapping("/blog-main/{id}/remove")
    public String blogPostDelete(@PathVariable(value = "id") long postId, Model model){
        Post post = postRepository.findById(postId).orElseThrow();
        String login = getCurrentUserLogin();
        if (post.getAutor() != login)
            return "home";
        postRepository.delete(post);
        return "redirect:/blog-main";
    }


    private String getCurrentUserLogin(){
        Authentication auth =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        return auth.getName();
    }
}





