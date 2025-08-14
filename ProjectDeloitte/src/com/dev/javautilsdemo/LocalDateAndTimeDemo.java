package com.dev.javautilsdemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateAndTimeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       LocalDateTime now = LocalDateTime.now();
       System.out.println(now);
       
      LocalDateTime of = LocalDateTime.of(2023,10,1,12,32,0);
       System.out.println(of);   
       
       
       LocalDateTime of1= now.plusDays(4);
       System.out.println(of1);
       
       LocalDateTime plusWeeks = now.plusWeeks(2);
       System.out.println(plusWeeks);
       
       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
       String format = now.format(formatter);
       System.out.println(format);
       
       boolean after =now.isAfter(of);
       System.out.println(after);
       
       boolean before= now.isBefore(of);
       System.out.println(before);
      
       
	}

}
