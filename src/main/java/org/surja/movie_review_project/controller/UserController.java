package org.surja.movie_review_project.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.surja.movie_review_project.dto.CreateReviewDto;
import org.surja.movie_review_project.dto.GetMovieReponseDto;
import org.surja.movie_review_project.service.UserService;


import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/search")
    public ResponseEntity<List<GetMovieReponseDto>> getMovieByKeyword(@RequestParam String name){
        return ResponseEntity.ok(userService.getMovieByName(name));
    }
    @GetMapping("/searchBy-genre")
    private ResponseEntity<List<GetMovieReponseDto>> getMovieByGenre(@RequestParam String genre){
        return ResponseEntity.ok(userService.getMovieByGenre(genre));
    }

    @PostMapping("/add-review")
    public ResponseEntity<String> postReview(@RequestBody CreateReviewDto reviewDto ){
        return ResponseEntity.ok(userService.addReview(reviewDto));
    }

}
