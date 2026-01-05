package com.example.ecomx.entity;

import jakarta.persistence.*;

import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user")
@Data
public class User extends AbstractAuditEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String uuid;

    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(length = 10)
    private String phone;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @PrePersist
    protected void onCreate() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID().toString();
        }
    }

    public static interface FirstNameStep {
        LastNameStep withFirstName(String firstName);
    }

    public static interface LastNameStep {
        EmailStep withLastName(String lastName);
    }

    public static interface EmailStep {
        PhoneStep withEmail(String email);
    }

    public static interface PhoneStep {
        PasswordStep withPhone(String phone);
    }

    public static interface PasswordStep {
        RoleStep withPassword(String password);
    }

    public static interface RoleStep {
        BuildStep withRole(Role role);
    }

    public static interface BuildStep {
        User build();
    }


    public static class Builder implements FirstNameStep, LastNameStep, EmailStep, PhoneStep, PasswordStep, RoleStep, BuildStep {
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String password;
        private Role role;

        private Builder() {
        }

        public static FirstNameStep user() {
            return new Builder();
        }

        @Override
        public LastNameStep withFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        @Override
        public EmailStep withLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        @Override
        public PhoneStep withEmail(String email) {
            this.email = email;
            return this;
        }

        @Override
        public PasswordStep withPhone(String phone) {
            this.phone = phone;
            return this;
        }

        @Override
        public RoleStep withPassword(String password) {
            this.password = password;
            return this;
        }

        @Override
        public BuildStep withRole(Role role) {
            this.role = role;
            return this;
        }

        @Override
        public User build() {
            User user = new User();
            user.setFirstName(this.firstName);
            user.setLastName(this.lastName);
            user.setEmail(this.email);
            user.setPhone(this.phone);
            user.setPassword(this.password);
            user.setRole(this.role);
            return user;
        }
    }
}
