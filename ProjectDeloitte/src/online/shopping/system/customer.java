package online.shopping.system;

public class customer {
	String name;
    String address;

    void login() {
        System.out.println(name + " logged in.");
    }

    void logout() {
        System.out.println(name + " logged out.");
    }

    void SelectProduct(String productName) {
        System.out.println("Product selected: " + productName);
    }

	public customer(String name, String address) {
		super();
		this.name = name;
		this.address = address;
	}

}
