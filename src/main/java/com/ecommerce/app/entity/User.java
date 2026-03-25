package com.ecommerce.app.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.CUSTOMER;

    @Column(nullable = false)
    private boolean enabled = true;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Order> orders = new ArrayList<>();

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Cart cart;

    public enum Role { CUSTOMER, ADMIN }

    public User() {}

    public static UserBuilder builder() { return new UserBuilder(); }

    public static class UserBuilder {
        private String firstName, lastName, email, password, phone;
        private Role role = Role.CUSTOMER;
        private boolean enabled = true;

        public UserBuilder firstName(String v) { this.firstName = v; return this; }
        public UserBuilder lastName(String v) { this.lastName = v; return this; }
        public UserBuilder email(String v) { this.email = v; return this; }
        public UserBuilder password(String v) { this.password = v; return this; }
        public UserBuilder phone(String v) { this.phone = v; return this; }
        public UserBuilder role(Role v) { this.role = v; return this; }
        public UserBuilder enabled(boolean v) { this.enabled = v; return this; }

        public User build() {
            User u = new User();
            u.firstName = firstName; u.lastName = lastName; u.email = email;
            u.password = password; u.phone = phone; u.role = role; u.enabled = enabled;
            return u;
        }
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { this.password = v; }
    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }
    public Role getRole() { return role; }
    public void setRole(Role v) { this.role = v; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean v) { this.enabled = v; }
    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> v) { this.addresses = v; }
    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> v) { this.orders = v; }
    public Cart getCart() { return cart; }
    public void setCart(Cart v) { this.cart = v; }
}
