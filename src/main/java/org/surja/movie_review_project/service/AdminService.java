package org.surja.movie_review_project.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.surja.movie_review_project.dto.CreateMovieDto;
import org.surja.movie_review_project.entity.Movie;
import org.surja.movie_review_project.repo.MovieRepo;


@Service
public class AdminService {

    @Autowired
    private MovieRepo movieRepo;

    @Transactional
    public String addMovie(CreateMovieDto movieDto){
        Movie movie = Movie.builder()
                .name(movieDto.getName())
                .genre(movieDto.getGenre())
                .rating(0.0)
                .build();
        movieRepo.save(movie);

        return "movie has successfully added with ID : "+movie.getId();
    }
}
