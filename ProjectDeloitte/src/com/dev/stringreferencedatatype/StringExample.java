package com.dev.stringreferencedatatype;

public class StringExample {
	
	
	public static void validateUserName(String userName) {
		boolean contains = userName.contains(" ");
		if(contains) {
			String[] split =userName.split(" ");
			for(String s:split) {
				System.out.println(s);
			}
		}
	}

	public static void validateEmailId(String email) {
		if(email.contains("@") && email.endsWith(".com")){
			System.out.println("Valid email pattern");
		}else {
			System.out.println("Invalid email pattern");

		}
	}
	
	public static void validatePwd(String password) {
		boolean hasAlphabet =false;
		boolean hasDigit =false;
		boolean hasSpecial = false;
		for(int i=0;i<password.length();i++) {
			char c=password.charAt(i);
			int ascii=(int) c;
			
			if((ascii>=65 && ascii<=90) || (ascii>=97 && ascii<=122)) {
				hasAlphabet =true;
			}else if(ascii >=48 && ascii<=57) {
				hasDigit=true;
			} else {
				hasSpecial =true;
			}
		}
		if(hasAlphabet && hasDigit && hasSpecial) {
			System.out.println("password contains alphabets,digits and specail characters");
		}else {
			System.out.println("password does not contain all 3 types");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String userName ="Roshini Reddy";
		String email ="roshini@gmail.com";
		String password="hi@123";
		validateUserName(userName);
		validateEmailId(email);
		validatePwd(password);

	}

}





//
//package com.dev.stringreferencedatatype;
//
//public class StringExample {
//	
//	public static void validateUserName(String userName) {
//		if (userName.contains(" ")) {
//			for (String s : userName.split(" ")) System.out.println(s);
//		}
//	}
//
//	public static void validateEmailId(String email) {
//		System.out.println(email.contains("@") && email.endsWith(".com") 
//			? "Valid email pattern" 
//			: "Invalid email pattern");
//	}
//	
//	public static void validatePwd(String password) {
//		boolean hasAlphabet = false, hasDigit = false, hasSpecial = false;
//		for (char c : password.toCharArray()) {
//			if (Character.isLetter(c)) hasAlphabet = true;
//			else if (Character.isDigit(c)) hasDigit = true;
//			else hasSpecial = true;
//		}
//		System.out.println(hasAlphabet && hasDigit && hasSpecial 
//			? "password contains alphabets,digits and special characters" 
//			: "password does not contain all 3 types");
//	}
//
//	public static void main(String[] args) {
//		String userName = "Roshini Reddy";
//		String email = "roshini@gmail.com";
//		String password = "hi@123";
//		validateUserName(userName);
//		validateEmailId(email);
//		validatePwd(password);
//	}
//}
