package org.surja.movie_review_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.surja.movie_review_project.entity.Review;


import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetMovieReponseDto {

    private String name;
    private Double rating;
    private String genre;
    private List<Review> reviews;

}
