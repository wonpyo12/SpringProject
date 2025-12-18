package com.mysite.sbb.review.Dto;


import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDto {

    @NotEmpty(message = "ID필수")
    private String placeId;

    @NotEmpty(message = "내용 필수")
    private String content;

    private int rating;

}
