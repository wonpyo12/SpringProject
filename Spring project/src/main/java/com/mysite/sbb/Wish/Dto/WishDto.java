package com.mysite.sbb.Wish.Dto;


import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishDto {
    private String placeId;
    private String placeName;
    private String address;
    private String category;
    private String placeUrl;
}
