package org.surja.movie_review_project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.surja.movie_review_project.entity.Review;


public interface ReviewRepo extends JpaRepository<Review,Long> {
    @Query(value="select avg(rating) from review where movie_id =?", nativeQuery = true)
    Double getReviewAverage(Long id) ;
}
