package com.example.authorhistory.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record ArticlePage(@JsonProperty("total_pages") int totalPages, List<Article> data) {
    public record Article(String title, @JsonProperty("story_title") String storyTitle){};
}
