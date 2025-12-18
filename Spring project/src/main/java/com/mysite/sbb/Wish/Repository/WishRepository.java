package com.mysite.sbb.Wish.Repository;

import com.mysite.sbb.Wish.Entity.Wish;
import com.mysite.sbb.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishRepository extends JpaRepository<Wish, Long> {

List<Wish> findByMember(Member member);

Optional<Wish> findByMemberAndPlaceId(Member member, String placeId);
}
