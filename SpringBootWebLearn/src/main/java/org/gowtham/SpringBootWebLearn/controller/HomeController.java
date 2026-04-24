package org.gowtham.SpringBootWebLearn.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
        return "index";
    }

    @RequestMapping("/add")
//    public String add(HttpServletRequest httpServletRequest, HttpSession session)
//    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, HttpSession httpSession)
//    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model)
    public ModelAndView add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, ModelAndView modelAndView){
//        int num1 = Integer.parseInt(httpServletRequest.getParameter("num1"));
//        int num2 = Integer.parseInt(httpServletRequest.getParameter("num2"));
        int sum = num1 + num2;
//        httpSession.setAttribute("result", sum);
//        model.addAttribute("result", sum);
        modelAndView.addObject("result", sum);
        modelAndView.setViewName("result");
//        return "result.jsp";
        return modelAndView;
    }
}
