package com.dev.javautilsdemo;

import java.time.LocalDate;
import java.time.LocalTime;

public class LocalDateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       LocalDate today = LocalDate.now();
       System.out.println(today);
       
       System.out.println(today.getYear());
       System.out.println(today.getMonthValue());
       System.out.println(today.getDayOfMonth());
       
       System.out.println(today.plusWeeks(2));
       System.out.println(today.minusDays(5));
      
       LocalDate of =LocalDate.of(1999, 6,19);
       System.out.println(of);
       
       LocalTime time = LocalTime.now();
       System.out.println(time);
       
       System.out.println(time.getHour() + ":" + time.getMinute() + ":" + time.getSecond());
       
       LocalTime noon = LocalTime.of(12,0);
       System.out.println(noon);
       
       LocalTime night = LocalTime.of(21,30);
       System.out.println(night);
       
       System.out.println(time.plusHours(2));
       System.out.println(time.minusMinutes(44));
       
       //isBefore and isAfter 

       System.out.println(today.isBefore(of)); // date comparison
       System.out.println(today.isAfter(of));

       System.out.println(time.isBefore(noon)); // time comparison
       System.out.println(time.isAfter(night));

	}

}
