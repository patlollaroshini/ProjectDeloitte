package com.dev.javautilsdemo;

import java.util.Calendar;

public class CalendarDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Calendar cal = Calendar.getInstance(); //current data and time
    System.out.println(cal.getTime()); //print current date and time
    
//    cal.set(Calendar.YEAR, 2024);  //set year 
//    cal.set(Calendar.MONTH, Calendar.DECEMBER); //set month
//    cal.set(Calendar.DAY_OF_MONTH,25); //set day of month
//    
    System.out.println(cal.getTime());
    
    System.out.println (cal.get(Calendar.YEAR));
    System.out.println ( cal.get(Calendar.MINUTE));
    System.out.println (cal.get(Calendar.DAY_OF_MONTH));
    
    cal.add(Calendar.YEAR, 1); //add 1 year to current date
    System.out.println(cal.getTime());
    
     cal.add(Calendar.MONTH, 1); //adding 1 month to current date
     System.out.println(cal.getTime());
     
     cal.add(Calendar.DAY_OF_MONTH, 1); // add 1 day to current date
     System.out.println(cal.getTime());    		
	}

}
