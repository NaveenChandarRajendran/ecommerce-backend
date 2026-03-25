package com.ecommerce.app.dto.response;

public class AddressResponse {
    private Long id; private String fullName; private String street;
    private String city; private String state; private String zipCode;
    private String country; private String phone; private boolean isDefault;

    public AddressResponse() {}

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String fullName; private String street;
        private String city; private String state; private String zipCode;
        private String country; private String phone; private boolean isDefault;

        public Builder id(Long v) { this.id = v; return this; }
        public Builder fullName(String v) { this.fullName = v; return this; }
        public Builder street(String v) { this.street = v; return this; }
        public Builder city(String v) { this.city = v; return this; }
        public Builder state(String v) { this.state = v; return this; }
        public Builder zipCode(String v) { this.zipCode = v; return this; }
        public Builder country(String v) { this.country = v; return this; }
        public Builder phone(String v) { this.phone = v; return this; }
        public Builder isDefault(boolean v) { this.isDefault = v; return this; }
        public AddressResponse build() {
            AddressResponse r = new AddressResponse();
            r.id = id; r.fullName = fullName; r.street = street; r.city = city;
            r.state = state; r.zipCode = zipCode; r.country = country;
            r.phone = phone; r.isDefault = isDefault; return r;
        }
    }

    public Long getId() { return id; } public void setId(Long v) { this.id = v; }
    public String getFullName() { return fullName; } public void setFullName(String v) { this.fullName = v; }
    public String getStreet() { return street; } public void setStreet(String v) { this.street = v; }
    public String getCity() { return city; } public void setCity(String v) { this.city = v; }
    public String getState() { return state; } public void setState(String v) { this.state = v; }
    public String getZipCode() { return zipCode; } public void setZipCode(String v) { this.zipCode = v; }
    public String getCountry() { return country; } public void setCountry(String v) { this.country = v; }
    public String getPhone() { return phone; } public void setPhone(String v) { this.phone = v; }
    public boolean isDefault() { return isDefault; } public void setDefault(boolean v) { this.isDefault = v; }
}
