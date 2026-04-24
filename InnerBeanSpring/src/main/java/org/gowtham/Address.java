package org.gowtham;

public class Address {
    private String doorNumber;
    private String street;
    private String city;
    private String district;

    public Address(String doorNumber, String street, String city, String district){
        this.doorNumber = doorNumber;
        this.street = street;
        this.city = city;
        this.district = district;
    }

    public String getAddress(){
        return doorNumber + ", " + street + ", " + city + ", " + district;
    }
}
