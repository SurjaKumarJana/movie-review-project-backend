package org.surja.movie_review_project.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.surja.movie_review_project.dto.CreateReviewDto;
import org.surja.movie_review_project.dto.GetMovieReponseDto;
import org.surja.movie_review_project.entity.Genre;
import org.surja.movie_review_project.entity.Movie;
import org.surja.movie_review_project.entity.Review;
import org.surja.movie_review_project.repo.MovieRepo;
import org.surja.movie_review_project.repo.ReviewRepo;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private ReviewRepo reviewRepo;

    @Autowired
    private MovieRepo movieRepo;


    public List<GetMovieReponseDto> getMovieByName(String keyword) {
        List<Movie> movieList = movieRepo.findByNameContainingIgnoreCase(keyword);
        if(movieList == null){
            return null;
        }
        List<GetMovieReponseDto> response = new ArrayList<>();
        for (Movie movie : movieList) {
            GetMovieReponseDto dto = GetMovieReponseDto.builder()
                    .name(movie.getName())
                    .rating(movie.getRating())
                    .genre(movie.getGenre().toString())
                    .reviews(movie.getReviews())
                    .build();
            response.add(dto);
        }
        return response;
    }


    public List<GetMovieReponseDto> getMovieByGenre(String genre){
        if(Arrays.stream(Genre.values()).noneMatch(g ->g.toString().equals(genre))){
            return null;
        }
        List<Movie> movieList = movieRepo.findByGenre(Genre.valueOf(genre));
        if(movieList == null){
            return null;
        }
        //sorting according the top rating
        movieList = movieList.stream()
                .sorted(Comparator.comparing(Movie::getRating,Comparator.reverseOrder()))
                .collect(Collectors.toList());

        List<GetMovieReponseDto> response = new ArrayList<>();
        for (Movie movie : movieList) {
            GetMovieReponseDto dto = GetMovieReponseDto.builder()
                    .name(movie.getName())
                    .rating(movie.getRating())
                    .genre(movie.getGenre().toString())
                    .reviews(movie.getReviews())
                    .build();
            response.add(dto);
        }
        return response;
    }


    public String addReview(CreateReviewDto reviewDto) {

        Movie movie = movieRepo.findByName(reviewDto.getMovie());
        if (movie == null) {
            return "Invalid movie name , please check";
        }
        Double avgRating = reviewRepo.getReviewAverage(movie.getId());
        if(avgRating ==null){
            movie.setRating(reviewDto.getRating());
        }
        else{
            movie.setRating((avgRating+reviewDto.getRating())/2);
        }


        Review review = Review.builder()
                .movie(movie)
                .comment(reviewDto.getComment())
                .rating(reviewDto.getRating())
                .build();
        reviewRepo.save(review);
        return "review added Successfully !";

    }
}