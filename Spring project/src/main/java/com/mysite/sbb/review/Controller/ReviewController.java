package com.mysite.sbb.review.Controller;


import com.mysite.sbb.member.entity.Member;
import com.mysite.sbb.member.service.MemberService;
import com.mysite.sbb.review.Dto.ReviewDto;
import com.mysite.sbb.review.Entity.Review;
import com.mysite.sbb.review.Service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    private final ReviewService reviewService;
    private final MemberService memberService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public ResponseEntity<String> createReview(@RequestBody ReviewDto reviewDto, Principal principal){
        Member member = this.memberService.getMember(principal.getName());
        this.reviewService.create(
                reviewDto.getPlaceId(),
                reviewDto.getContent(),
                reviewDto.getRating(),
                member
        );
        return ResponseEntity.ok("리뷰 등록 성공");
    }
    @GetMapping("/list/{placeId}")
    @ResponseBody
    public ResponseEntity<List<Review>> getReviews(@PathVariable("placeId")String placeId){
        List<Review> reviews =this.reviewService.getList(placeId);
        return ResponseEntity.ok(reviews);
    }
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/modify/{id}")
    @ResponseBody
    public ResponseEntity<String> modifyReview(@PathVariable("id") Long id,
                                               @RequestBody ReviewDto reviewDto,
                                               Principal principal){

        Review review = this.reviewService.getReview(id);
        if (!review.getAuthor().getUsername().equals(principal.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("수정 권한이 없습니다.");
        }
        this.reviewService.modify(review,reviewDto.getContent(),reviewDto.getRating());
        return ResponseEntity.ok("수정성공");
    }
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public ResponseEntity<String> deleteReview(@PathVariable("id") Long id,
                                               Principal principal){
        Review review = this.reviewService.getReview(id);
        if (!review.getAuthor().getUsername().equals(principal.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("삭제 권한이 없습니다.");
        }
        this.reviewService.delete(review);
        return ResponseEntity.ok("삭제 성공");
    }
}
