package org.gowtham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        ReportService salesReport = context.getBean("salesReport" , ReportService.class);
        salesReport.generate();

//        ReportService hrReport = context.getBean("hrReport", ReportService.class);
//        hrReport.generate();
    }
}
