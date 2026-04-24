package org.gowtham;

public class DataBaseService {
    private String databaseName;
    private int timeout;

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    public void showDBName(){
        System.out.println(databaseName);
    }
    public void connect(){
        System.out.println("Database service set connecting: " + timeout + "ms");
    }
}
