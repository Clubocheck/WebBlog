package com.webBlog.MyBlog.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title, anons, fullText;

    @Column(unique = true)
    private String autor;

    public Post(String title, String anons, String fullText, String login) {
        this.title = title;
        this.anons = anons;
        this.fullText = fullText;
        autor = login;
    }

    public Post() {
    }
}
