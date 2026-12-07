
package com.src.model;

public final class Address {

    private final String houseNumber;
    private final String street;
    private final String city;
    private final String state;
    private final String pinCode;

    public Address(String houseNumber, String street,
                   String city, String state, String pinCode) {

        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void displayAddress() {

        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Pin Code: " + pinCode);
    }
}
