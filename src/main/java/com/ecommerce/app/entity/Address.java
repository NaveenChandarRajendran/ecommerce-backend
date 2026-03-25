package com.ecommerce.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "addresses")
public class Address extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "full_name", nullable = false, length = 200)
    private String fullName;

    @Column(nullable = false, length = 500)
    private String street;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(nullable = false, length = 100)
    private String state;

    @Column(name = "zip_code", nullable = false, length = 20)
    private String zipCode;

    @Column(nullable = false, length = 100)
    private String country;

    @Column(length = 20)
    private String phone;

    @Column(name = "is_default")
    private boolean isDefault = false;

    public Address() {}

    public static AddressBuilder builder() { return new AddressBuilder(); }

    public static class AddressBuilder {
        private User user; private String fullName, street, city, state, zipCode, country, phone;
        private boolean isDefault = false;

        public AddressBuilder user(User v) { this.user = v; return this; }
        public AddressBuilder fullName(String v) { this.fullName = v; return this; }
        public AddressBuilder street(String v) { this.street = v; return this; }
        public AddressBuilder city(String v) { this.city = v; return this; }
        public AddressBuilder state(String v) { this.state = v; return this; }
        public AddressBuilder zipCode(String v) { this.zipCode = v; return this; }
        public AddressBuilder country(String v) { this.country = v; return this; }
        public AddressBuilder phone(String v) { this.phone = v; return this; }
        public AddressBuilder isDefault(boolean v) { this.isDefault = v; return this; }

        public Address build() {
            Address a = new Address();
            a.user = user; a.fullName = fullName; a.street = street; a.city = city;
            a.state = state; a.zipCode = zipCode; a.country = country;
            a.phone = phone; a.isDefault = isDefault;
            return a;
        }
    }

    public User getUser() { return user; }
    public void setUser(User v) { this.user = v; }
    public String getFullName() { return fullName; }
    public void setFullName(String v) { this.fullName = v; }
    public String getStreet() { return street; }
    public void setStreet(String v) { this.street = v; }
    public String getCity() { return city; }
    public void setCity(String v) { this.city = v; }
    public String getState() { return state; }
    public void setState(String v) { this.state = v; }
    public String getZipCode() { return zipCode; }
    public void setZipCode(String v) { this.zipCode = v; }
    public String getCountry() { return country; }
    public void setCountry(String v) { this.country = v; }
    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }
    public boolean isDefault() { return isDefault; }
    public void setDefault(boolean v) { this.isDefault = v; }
}
