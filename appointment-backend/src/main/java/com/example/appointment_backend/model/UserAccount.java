package com.example.appointment_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_account")
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String username;

    @Column(nullable=false)
    private String password; // for quick testing plaintext. Later use BCrypt.

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private Role role;

    @Column(name="display_name")
    private String displayName;

    public enum Role { ADMIN, DOCTOR }

    // Constructors
    public UserAccount() {}

    public UserAccount(String username, String password, Role role, String displayName) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.displayName = displayName;
    }

    // Getters & setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }

    public String getPassword(){ return password; }
    public void setPassword(String password){ this.password = password; }

    public Role getRole(){ return role; }
    public void setRole(Role role){ this.role = role; }

    public String getDisplayName(){ return displayName; }
    public void setDisplayName(String displayName){ this.displayName = displayName; }
}
