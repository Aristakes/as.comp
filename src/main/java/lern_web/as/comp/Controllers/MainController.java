package lern_web.as.comp.Controllers;

import lern_web.as.comp.Services.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {


    @Autowired
    private MainService mainService;

    @GetMapping("/")
    public String getStartPage(){
        return "homePage/home_page.html";
    }


}
