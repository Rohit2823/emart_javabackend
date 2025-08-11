package com.example.dtos;

public class AuthResponse {
    private String token;
    public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getLoyaltyPoints() {
		return loyaltyPoints;
	}
	public void setLoyaltyPoints(int loyaltyPoints) {
		this.loyaltyPoints = loyaltyPoints;
	}
	public boolean isLoyalty() {
		return loyalty;
	}
	public void setLoyalty(boolean loyalty) {
		this.loyalty = loyalty;
	}
	private String username;
	private String phoneNo;
	private String email;
	private int loyaltyPoints;
	 private boolean loyalty;
    // getters and setters
}
