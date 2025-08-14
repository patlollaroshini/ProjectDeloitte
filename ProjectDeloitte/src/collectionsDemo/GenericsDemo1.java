package collectionsDemo;

class Container<T> {
	T var;

	public void display() {
		System.out.println(var);
	}

	public T getVar() {
		return var;
	}

	public void setVar(T var) {
		this.var = var;
	}
}

class ContainerNumber<T extends Number> {
	T var;

	public void display() {
		System.out.println(var);
	}

	public T getVar() {
		return var;
	}

	public void setVar(T var) {
		this.var = var;
	}
}




public class GenericsDemo1 {

	public static void main(String[] args) {

		Container<Integer> obj = new Container<>();
		obj.setVar(100);
		Integer var = obj.getVar();
		System.out.println(var);
		obj.display();

		Container<String> obj1 = new Container<>();
		obj1.setVar("100");
		String varStr = obj1.getVar();
		System.out.println(varStr);
		obj1.display();

		Employee emp1 = new Employee(111, "Kim Smith", 45, 450000.00);
		Container<Employee> empObj = new Container<>();
		empObj.setVar(emp1);

		Employee var2 = empObj.getVar();

		System.out.println(var2.getEmpId() + ":" + var2.getEmpName());
		empObj.display();

		ContainerNumber<Integer> intObj = new ContainerNumber<>();
		intObj.display();
		intObj.setVar(1000);
		System.out.println(intObj.getVar());

		ContainerNumber<Double> doubleObj = new ContainerNumber<>();
		doubleObj.setVar(1000.0);
		doubleObj.display();

		System.out.println(doubleObj.getVar());

		// ContainerNumber<Object>strObj = new ContainerNumber<>();

	}

}
