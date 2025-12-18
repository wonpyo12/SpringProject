package com.mysite.sbb.review.Service;


import com.mysite.sbb.member.entity.Member;
import com.mysite.sbb.review.Entity.Review;
import com.mysite.sbb.review.repository.Reviewrepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final Reviewrepository reviewrepository;
    @Transactional
    public Review create(String placeId, String content, int rating, Member author){
        Review review =new Review();
        review.setPlaceId(placeId);
        review.setContent(content);
        review.setRating(rating);

        review.setAuthor(author);

        this.reviewrepository.save(review);
        return  review;
    }
    public List<Review> getList(String placeId){
        return this.reviewrepository.findByplaceId(placeId);
    }
    @Transactional
    public void modify(Review review, String content, int rating){
        review.setContent(content);
        review.setRating(rating);

        this.reviewrepository.save(review);
    }

    @Transactional
    public void delete(Review review){
        this.reviewrepository.delete(review);
    }

    public Review getReview(Long id) {
        return this.reviewrepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("리뷰를 못찾아요"));
    }
}
