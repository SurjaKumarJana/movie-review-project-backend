package org.surja.movie_review_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.surja.movie_review_project.entity.Genre;
import org.surja.movie_review_project.entity.Movie;


import java.util.List;

public interface MovieRepo extends JpaRepository<Movie,Long> {

    List<Movie> findByNameContainingIgnoreCase(String keyword);

    Movie findByName(String name);

    List<Movie> findByGenre(Genre genre);
}
