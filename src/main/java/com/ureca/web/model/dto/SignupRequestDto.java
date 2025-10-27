package com.ureca.web.model.dto;

public class SignupRequestDto {
    private String username;
    private String foreignerId;
    private String name;
    private String password;
    private String phone;
    private String email;
    private String birthDate; // "YYYY-MM-DD" 문자열

    // getter & setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getForeignerId() { return foreignerId; }
    public void setForeignerId(String foreignerId) { this.foreignerId = foreignerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
}
