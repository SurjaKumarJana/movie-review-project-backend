package org.surja.movie_review_project.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.surja.movie_review_project.dto.CreateMovieDto;
import org.surja.movie_review_project.service.AdminService;


@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/add")
    private ResponseEntity<String> addMovie(@RequestBody CreateMovieDto movieDto){

        int i;
        return ResponseEntity.ok(adminService.addMovie(movieDto));

    }
}
