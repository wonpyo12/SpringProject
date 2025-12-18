package com.mysite.sbb.Wish.Entity;

import com.mysite.sbb.member.entity.Member;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Wish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placeId;
    private String placeName;
    private String categoryName;
    private String address;
    private String placeUrl;

    private LocalDateTime createData;

    @ManyToOne
    private Member member;

}
