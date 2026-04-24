package org.gowtham;

import java.util.Properties;

public class DatabaseConfig {
    private Properties dbProperties;

    public void setDbProperties(Properties dbProperties){
        this.dbProperties = dbProperties;
    }

    public void displayConfiguration(){
        System.out.println("Database Properties: " + dbProperties);
    }
}
