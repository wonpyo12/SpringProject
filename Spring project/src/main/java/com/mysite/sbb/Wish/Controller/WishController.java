package com.mysite.sbb.Wish.Controller;

import com.mysite.sbb.Wish.Dto.WishDto;
import com.mysite.sbb.Wish.Entity.Wish;
import com.mysite.sbb.Wish.Service.WishService;
import com.mysite.sbb.member.entity.Member;
import com.mysite.sbb.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RequestMapping("/wish")
@RequiredArgsConstructor
@Controller
public class WishController {

    private final WishService wishService;
    private final MemberService memberService;


    @PreAuthorize("isAuthenticated()")
    @PostMapping("/toggle")
    @ResponseBody
    public ResponseEntity<Boolean> toggleWish(@RequestBody WishDto wishDto, Principal principal){
        Member member =this.memberService.getMember((principal.getName()));
        boolean isWished =this.wishService.toggle(
                member, wishDto.getPlaceId(),wishDto.getPlaceName(),
                wishDto.getAddress(),wishDto.getCategory(),wishDto.getPlaceUrl()
        );
        return ResponseEntity.ok(isWished);
    }

    @GetMapping("/status/{placeId}")
    @ResponseBody
    public ResponseEntity<Boolean>checkStatus(@PathVariable("placeId")String placeId,Principal principal){
        if(principal == null)return ResponseEntity.ok(false);
        Member member = this.memberService.getMember(principal.getName());
        return ResponseEntity.ok(this.wishService.isWished(member,placeId));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/List")
    public String list(Model model,Principal principal){
        Member member =this.memberService.getMember(principal.getName());
        List<Wish> wishList = this.wishService.getList(member);
        model.addAttribute("wishList",wishList);
        return "wish/wishList";
    }
}
