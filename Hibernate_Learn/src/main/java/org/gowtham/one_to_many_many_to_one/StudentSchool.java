package org.gowtham.one_to_many_many_to_one;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class StudentSchool {
    @Id
    private int rollNumber;
    private String studentName;
    private String mobileNumber;
    @ManyToOne()
    private TeacherSchool teacherSchool;

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public TeacherSchool getTeacherSchool() {
        return teacherSchool;
    }

    public void setTeacherSchool(TeacherSchool teacherSchool) {
        this.teacherSchool = teacherSchool;
    }

    @Override
    public String toString() {
        return "StudentSchool{" +
                "rollNumber=" + rollNumber +
                ", studentName='" + studentName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", teacherSchool=" + teacherSchool +
                '}';
    }
}
