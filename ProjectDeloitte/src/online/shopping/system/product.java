package online.shopping.system;

public class product {
	String name;
    double price;
    int quantityAvailable;

    public product(String name, double price, int quantityAvailable) {
		super();
		this.name = name;
		this.price = price;
		this.quantityAvailable = quantityAvailable;
	}

	void order() {
        System.out.println("Product ordered.");
    }

    void changePrice() {
        System.out.println("Price changed.");
    }
}
