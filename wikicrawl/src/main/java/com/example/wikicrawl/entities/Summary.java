package com.example.wikicrawl.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.List;

@Entity
@Table(name = "Summaries")
public class Summary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Min(value = 1, message = "Depth must be at least 1")
    @Max(value = 3, message = "Depth cannot exceed 3 to protect system memory")
    @Column(nullable = false)
    private int depth;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Lob
    @Column(nullable = false)
    private String content;

    @OneToMany(mappedBy = "summary", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<Subpage> subpages;

    @Column(nullable = false)
    private String link;

    public Summary() {
    }

    public Summary(User user, int depth, String title, String description, String content, List<Subpage> subpages, String link) {
        this.user = user;
        this.depth = depth;
        this.title = title;
        this.description = description;
        this.content = content;
        this.subpages = subpages;
        this.link = link;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = depth;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<Subpage> getSubpages() {
        return subpages;
    }

    public void setSubpages(List<Subpage> subpages) {
        this.subpages = subpages;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    @Override
    public String toString() {
        return "Summary{" +
                "id=" + id +
                ", depth=" + depth +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", link='" + link + '\'' +
                '}';
    }
}
