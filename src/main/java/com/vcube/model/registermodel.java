package com.vcube.model;

public class registermodel {
	private String Username;
	private String email;
	private String password;
	private String role;

	public String getUsername() {
		return Username;
	}

	public void setUsername(String Username) {
		this.Username=Username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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
		return "registermodel [Username=" + Username + ", email=" + email + ", password=" + password + ", role=" + role
				+ "]";
	}

	
}
