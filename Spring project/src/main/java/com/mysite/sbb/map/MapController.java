package com.mysite.sbb.map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MapController {
    @GetMapping("/map")
    public String map(Model model,@RequestParam(value = "keyword",required = false)String keyword){
        if(keyword != null){
            model.addAttribute("keyword",keyword);
        }
        return "map/maphome";
    }
}
