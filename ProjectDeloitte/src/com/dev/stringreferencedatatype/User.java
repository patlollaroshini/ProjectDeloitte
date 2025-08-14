package com.dev.stringreferencedatatype;

public class User {
	
    private String userName;
    private String email;
    private String password;

    public User(String userName, String email, String password) {
    	
        this.userName = userName;
        this.email = email;
        this.password = password;
    }

    public boolean isValidUserName() {
        return userName != null && userName.trim().matches("[A-Za-z]+\\s+[A-Za-z]+");
    }

    public boolean isValidEmail() {
    	return email != null && email.matches(".*@.*\\.com$");
     }


    public boolean isValidPassword() {
        return password != null &&
               password.matches(".*[A-Za-z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[^A-Za-z0-9].*");
    }
    
    public boolean equalsIgnoreCase(User u) {
        return this.email.equalsIgnoreCase(u.email);
    }

    
   public static void main(String[] args) {
	   
        User u1 = new User("roshini", "rosh12@gmail.com", "hrwir@!345");
        User u2 = new User("welcome", "hello@gmail", "i@123");
        User u3 = new User("Roshini Reddy","patlol.com","call@098");

        System.out.println("Username valid1: " + u1.isValidUserName());
        System.out.println("Email valid?1: " + u1.isValidEmail());
        System.out.println("Password valid1: " + u1.isValidPassword());
        System.out.println("Emails match (ignore case)1: " + u1.equalsIgnoreCase(u2));
        
        System.out.println("********************");

        System.out.println("Email valid? 2: " + u2.isValidEmail());
        System.out.println("Emails match (ignore case)1: " + u2.equalsIgnoreCase(u3));

        System.out.println("Username valid1: " + u3.isValidUserName());

        
    }
}
