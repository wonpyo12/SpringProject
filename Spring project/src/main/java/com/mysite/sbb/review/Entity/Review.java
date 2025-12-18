package com.mysite.sbb.review.Entity;


import com.mysite.sbb.member.entity.Member;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="review_id")
    private long id;

    private String placeId;

    @Column(columnDefinition = "TEXT")
    private String content;

    private int rating;



    @ManyToOne
    private Member author;
}
