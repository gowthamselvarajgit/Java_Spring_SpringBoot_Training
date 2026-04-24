package org.gowtham;

public class EmailService {
    private String email;
    private int timeout;

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public void showEmail(){
        System.out.println(email);
    }

    public void sendEmail(){
        System.out.println("Email Service timeout: " + timeout + "ms");
    }
}
