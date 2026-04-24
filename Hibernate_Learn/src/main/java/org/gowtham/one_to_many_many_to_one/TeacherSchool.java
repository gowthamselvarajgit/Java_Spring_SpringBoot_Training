package org.gowtham.one_to_many_many_to_one;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class TeacherSchool {
    @Id
    private int employeeId;
    private String teacherName;
    private String mobileNumber;
    @OneToMany(mappedBy = "teacherSchool")
    private List<StudentSchool> studentSchool;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public List<StudentSchool> getStudentSchool() {
        return studentSchool;
    }

    public void setStudentSchool(List<StudentSchool> studentSchool) {
        this.studentSchool = studentSchool;
    }

    @Override
    public String toString() {
        return "TeacherSchool{" +
                "employeeId=" + employeeId +
                ", teacherName='" + teacherName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", studentSchool=" + studentSchool +
                '}';
    }
}
