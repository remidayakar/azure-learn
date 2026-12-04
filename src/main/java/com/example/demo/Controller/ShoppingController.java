package com.example.demo.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Shopping;

@RestController
public class ShoppingController {
    @GetMapping("/shopping")
    public String shopping(@RequestParam String[] fruits, @RequestParam int aq, @RequestParam int bq, @RequestParam int oq, @RequestParam int gq, Model model) {
        Shopping s = new Shopping();
        s.setFruits(String.join(",",fruits));
        s.setAq(aq);
        s.setBq(bq);
        s.setOq(oq);
        s.setGq(gq);
        model.addAttribute("s",s);

        return "Selected fruits: " + fruits[0] + "<br>Apple Quantity: " + aq + "<br>Banana Quantity: " + bq + "<br>Orange Quantity: " + oq + "<br>Grapes Quantity: " + gq + "<br> Order placed successfully!!!";


    }

}
