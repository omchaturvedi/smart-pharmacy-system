package com.pharmacy.model;

import jakarta.persistence.*;

/**
 * Admin entity — extends base User with system-level privileges.
 * Demonstrates OOP Inheritance from the base User class.
 * Admin is the only role that can approve pharmacist licenses,
 * override inventory stock, and view all system analytics.
 */
@Entity
@Table(name = "admins")
@PrimaryKeyJoinColumn(name = "user_id")
public class Admin extends User {

    public enum AdminPermissionLevel {
        SUPER_ADMIN,   // Can create/delete other admins
        SYSTEM_ADMIN   // Full access except admin management
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AdminPermissionLevel permissionLevel;

    @Column(nullable = false)
    private Boolean isTwoFactorEnabled = false;

    // Constructors
    public Admin() {
        super();
        setRole(UserRole.ADMIN);
    }

    public Admin(String username, String password, String name, String email,
                 String contact, AdminPermissionLevel permissionLevel) {
        super(username, password, name, email, contact, UserRole.ADMIN);
        this.permissionLevel = permissionLevel;
        this.isTwoFactorEnabled = false;
    }

    // Getters and Setters (Encapsulation)
    public AdminPermissionLevel getPermissionLevel() {
        return permissionLevel;
    }

    public void setPermissionLevel(AdminPermissionLevel permissionLevel) {
        this.permissionLevel = permissionLevel;
    }

    public Boolean getIsTwoFactorEnabled() {
        return isTwoFactorEnabled;
    }

    public void setIsTwoFactorEnabled(Boolean isTwoFactorEnabled) {
        this.isTwoFactorEnabled = isTwoFactorEnabled;
    }

    /**
     * OOP Polymorphism: Overrides the base displayRole() if present.
     * Returns a display-friendly admin role label.
     */
    public String getDisplayRole() {
        return "System Administrator [" + permissionLevel.name() + "]";
    }
}
