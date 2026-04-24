package org.gowtham.SpringBootWeb1;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/gowtham")
    public String home(){
        return "index.jsp";
    }

//    @RequestMapping("/add")
//    public String add(HttpServletRequest httpServletRequest, HttpSession httpSession){
//        int num1 = Integer.parseInt(httpServletRequest.getParameter("num1"));
//        int num2 = Integer.parseInt(httpServletRequest.getParameter("num2"));
//        int result = num1 + num2;
//        httpSession.setAttribute("result", result);
//        System.out.println(result);
//        return "result.jsp";
//    }

    @RequestMapping("/add")
    public String add(int num1, int num2){
        int result = num1 + num2;

    }
}
