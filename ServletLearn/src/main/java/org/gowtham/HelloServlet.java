package org.gowtham;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {


    public void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){
        System.out.println("In Service");
    }
}
