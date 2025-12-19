package com.example.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class AuthResponse {
	 private String token;

	 public AuthResponse(String token)
	 {
		 this.setToken(token);
	 }

	 public String getToken() {
		return token;
	 }

	 public void setToken(String token) {
		this.token = token;
	 }
	 
	 
	 
	 
}
