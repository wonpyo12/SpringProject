package com.mysite.sbb.Wish.Service;

import com.mysite.sbb.Wish.Entity.Wish;
import com.mysite.sbb.Wish.Repository.WishRepository;
import com.mysite.sbb.member.entity.Member;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class WishService {
    private final WishRepository wishRepository;

    @Transactional
    public boolean toggle(Member member,String placeId,String placeName, String address,String category, String url){
        Optional<Wish> _wish = this.wishRepository.findByMemberAndPlaceId(member,placeId);

        if(_wish.isPresent()){
            this.wishRepository.delete(_wish.get());
            return false;
        }else{
            Wish wish = new Wish();
            wish.setMember(member);
            wish.setPlaceId(placeId);
            wish.setPlaceName(placeName);
            wish.setAddress(address);
            wish.setCategoryName(category);
            wish.setPlaceUrl(url);
            wish.setCreateData(LocalDateTime.now());
            this.wishRepository.save(wish);
            return true;
        }

    }
    public boolean isWished(Member member,String placeId){
        return this.wishRepository.findByMemberAndPlaceId(member, placeId).isPresent();


    }
    public List<Wish> getList(Member member){
        return this.wishRepository.findByMember(member);
    }

}
