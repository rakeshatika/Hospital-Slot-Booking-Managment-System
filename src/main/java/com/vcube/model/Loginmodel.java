package com.vcube.model;

public class Loginmodel {

    private int userid;
    private String username;
    private String password;
    private String role;

    public Loginmodel() {}

    public Loginmodel(int userid, String username, String password) {
        this.userid = userid;
        this.username = username;
        this.password = password;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Loginmodel [userid=" + userid + ", username=" + username +
               ", password=" + password + ", role=" + role + "]";
    }
}