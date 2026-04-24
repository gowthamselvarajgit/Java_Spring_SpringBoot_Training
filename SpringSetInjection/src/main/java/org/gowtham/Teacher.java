package org.gowtham;

import java.util.Set;

public class Teacher {
    public String name;
    public Set<String> studentMobileNumber;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<String> getStudentMobileNumber() {
        return studentMobileNumber;
    }

    public void setStudentMobileNumber(Set<String> studentMobileNumber) {
        this.studentMobileNumber = studentMobileNumber;
    }
}
