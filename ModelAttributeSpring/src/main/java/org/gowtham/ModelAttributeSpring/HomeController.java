package org.gowtham.ModelAttributeSpring;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String home(){
        return "index";
    }

//    @RequestMapping("/addEmployee")
//    public ModelAndView addEmployee(@RequestParam("employeeId") int employeeId, @RequestParam("employeeName") String employeeName, ModelAndView modelAndView){
//        Employee employee = new Employee();
//        employee.setEmployeeId(employeeId);
//        employee.setEmployeeName(employeeName);
//        modelAndView.addObject("employee", employee);
//        modelAndView.setViewName("employee");
//        return modelAndView;
//    }

//    @RequestMapping("/addEmployee")
//    public String addEmployee(@ModelAttribute Employee employee){
//        return "employee";
//    }

    @RequestMapping("/addEmployee")
    public String addEmployee(Employee employee){
        return "employee";
    }
}

