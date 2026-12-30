package oops;

class Mobile{
	private String brand;
	private String model;
	private double price;
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getModel() {
		return model;
	}
	public void setPrice(double price) {
		this.price=price;
	}
	public double getPrice() {
		return price;
	}
}

public class GetSetMobile {
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.setBrand("Redmi");
		m.setModel("Note 13 Pro");
		m.setPrice(27000);
		System.out.println("Brand:"+m.getBrand());
		System.out.println("Brand:"+m.getModel());
		System.out.println("Brand:"+m.getPrice(1));
		
	}

}
