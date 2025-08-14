package collectionsDemo;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class BankHashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Customer, Account> customerAccDetails = new HashMap<>();
		customerAccDetails.put(new Customer(1111, "smith"), new Account(123456, 100000.0));
		customerAccDetails.put(new Customer(2222, "Allan"), new Account(456788, 200000.0));
		customerAccDetails.put(new Customer(3333, "Jones"), new Account(345326, 100000.0));
		customerAccDetails.put(new Customer(4444, "Stancy"), new Account(678421, 600000.0));

		//to display only - customer name from customer class and balance from account class
		Set<Entry<Customer, Account>> custDetails = customerAccDetails.entrySet();

		for (Entry<Customer, Account> item : custDetails) {
			Customer c = item.getKey();
			Account a = item.getValue();
			System.out.println(c.getCustName() + "-" + a.getBalance());

		}
	}
}
