package com.example.authorhistory.model;

import java.util.List;

public record ArticleUserPage(List<User> data){
    public record User(String about){};
}
