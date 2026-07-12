package com.vaultcore.model;

public class Customer extends Person {

    private String email;

    public Customer(Long id, String name, String email) {
        super(id, name);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{id=" + getId()
                + ", name='" + getName()
                + "', email='" + email + "'}";
    }
}