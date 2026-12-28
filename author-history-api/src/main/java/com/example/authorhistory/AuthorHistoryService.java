package com.example.authorhistory;

import com.example.authorhistory.model.ArticlePage;
import com.example.authorhistory.model.ArticleUserPage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorHistoryService {


    private final RestTemplate restTemplate;
    private final String base_url;

    public AuthorHistoryService(RestTemplate restTemplate,@Value("${hackerrank.api.base-url}") String base_url){
        this.restTemplate = restTemplate;
        this.base_url = base_url;
    }

    public List<String> getAuthorHistory(String authorName){

        List<String> history = new ArrayList<>();

        addAbout(history,authorName);
        addArticleTitles(history, authorName);

        return history;
    }


    private void addAbout(List<String> history, String authorName){

        String url = base_url + "/article_users?username=" + authorName;

        //System.out.println(base_url);
        URI uri = URI.create(url);

        //System.out.println("We are here");
        ArticleUserPage response =
                restTemplate.getForObject(
                        uri,
                        ArticleUserPage.class
                );
        System.out.println(response);

        if(response==null || response.data()==null){
            return;
        }
        //System.out.println("Response is not null");

        for(ArticleUserPage.User user: response.data()){
            if(hasText(user.about())){
                history.add(user.about());
            }
        }

    }

    private void addArticleTitles(List<String> history, String authorName){

        int pages=1;
        int totalPages=1;

        String url = base_url + "/articles?author=" + authorName + "&page=" +pages;

        URI uri = URI.create(url);

        while(pages<=totalPages) {

            ArticlePage response =
                    restTemplate.getForObject(
                            uri,
                            ArticlePage.class
                    );

            //System.out.println("We are here");

            if (response == null || response.data() == null) {
                return;
            }

            //System.out.println("Response is not null");

            for (ArticlePage.Article article : response.data()) {
                if (hasText(article.title())) {
                    history.add(article.title());
                } else if (hasText(article.storyTitle())) {
                    history.add(article.storyTitle());
                }
                //If Neither, don't add anything
            }

            totalPages = response.totalPages();
            pages++;
        }
    }

    private boolean hasText(String value){
        return value!=null && !value.isBlank();
    }

}
