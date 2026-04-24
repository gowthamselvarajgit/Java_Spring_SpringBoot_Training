package org.gowtham;

import javax.annotation.PostConstruct;

public class ReportService {
    private String header;
    private String footer;
    private String reportName;

    public void setHeader(String header) {
        this.header = header;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }
    public void setReportName(String reportName) {
        this.reportName = reportName;
    }


    @PostConstruct
    public void generate(){
        System.out.println("Hai");
        System.out.println(header);
        System.out.println(reportName);
        System.out.println(footer);
    }
}
