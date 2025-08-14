package com.dev.javautilsdemo;

import java.util.Date;

public class DateApiDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date now = new Date(); // current date and time
		System.out.println(now);

		Date specificDate = new Date(173529600000L); // specific date(i milliseconds
		System.out.println(specificDate);

		System.out.println(now.getDay()); // get day of month (deprecated(
		System.out.println(now.getMonth()); // get month(deprectaed);
		System.out.println(now.getYear());
		System.out.println(now.getHours());
		System.out.println(now.getMinutes());
		System.out.println(now.getSeconds());
		System.out.println(now.getTime());
		System.out.println(now.getDate());

		System.out.println(now.after(specificDate));
		System.out.println(now.before(specificDate));

	}

}
