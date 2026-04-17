package ra.edu.bai2.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bai2")
public class HomeController {
    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Minh") String guestName, Model model) {

        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");

        return "home-page";
    }
}
