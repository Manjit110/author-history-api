package com.example.authorhistory;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class AuthorHistoryController {

    private final AuthorHistoryService service;

    public AuthorHistoryController(AuthorHistoryService service){
        this.service = service;
    }

    @GetMapping("/api/author-history")
    public List<String> getAuthorHistory(@RequestParam("authorName") String authorName){

        if(authorName.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Author name cannot be empty");
        }

        try {
            return service.getAuthorHistory(authorName);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Something went wrong while calling the external API's");
        }

    }
}
