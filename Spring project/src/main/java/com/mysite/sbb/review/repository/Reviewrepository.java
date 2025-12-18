package com.mysite.sbb.review.repository;

import com.mysite.sbb.review.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface Reviewrepository extends JpaRepository<Review, Long> {
    List<Review> findByplaceId(String placeId);
}
