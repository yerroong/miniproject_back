package com.ureca.web.model.entity;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;  // 로그인용 ID, 중복 불가

    @Column(name = "foreigner_id")
    private String foreignerId; // 외국인 등록번호 (optional)

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String password;

    private Date birthDate;
    private String phone;

    @Column(unique = true)
    private String email;

    // getter & setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getForeignerId() { return foreignerId; }
    public void setForeignerId(String foreignerId) { this.foreignerId = foreignerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
