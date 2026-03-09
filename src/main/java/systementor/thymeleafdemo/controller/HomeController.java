package systementor.thymeleafdemo.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {


    @GetMapping("/")
    public String home(Model model){

        List<String> users = List.of(
                "Yahya",
                "Elias"
        );





        model.addAttribute("users", users);
        model.addAttribute("age", 35);
        model.addAttribute("name", "Yahya");
        model.addAttribute("lastname", "Hussein");
        model.addAttribute("LoggedIn", false);
        return "index";
    }


    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

    /*
        BROWSER
        Controller
        Thymeleaf Template
        HTML
        Browser

     */




}
