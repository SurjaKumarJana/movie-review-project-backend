package org.surja.movie_review_project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateReviewDto {

    private String movie;

    private String comment;

    private Double rating ; //individual rating given in review




}
