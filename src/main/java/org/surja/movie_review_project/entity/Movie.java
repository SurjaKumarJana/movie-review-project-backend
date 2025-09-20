package org.surja.movie_review_project.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double rating; // average rating of all review

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @OneToMany(mappedBy="movie", cascade=CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Review> reviews;


}
