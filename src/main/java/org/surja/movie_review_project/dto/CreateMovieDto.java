package org.surja.movie_review_project.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.surja.movie_review_project.entity.Genre;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateMovieDto {

    private String name;

    private Genre genre;

}
