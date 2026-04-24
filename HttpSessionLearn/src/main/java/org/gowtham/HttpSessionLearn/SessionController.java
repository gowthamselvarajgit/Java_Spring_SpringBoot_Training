package org.gowtham.HttpSessionLearn;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SessionController {
    @RequestMapping("/login")
    public String login(){
        System.out.println("Method Called");
        return "login";
    }

    @RequestMapping("/dashboard")
    public String dashboard(HttpServletRequest httpServletRequest, HttpSession httpSession){

        return "dashboard";
    }
}
