package org.gowtham;

public class Student {
    private Writer writerVar;


    public void setWriterVar(Writer writerVar){
        this.writerVar = writerVar;
    }

    public void writeExam(){
        writerVar.writer();
    }
}
