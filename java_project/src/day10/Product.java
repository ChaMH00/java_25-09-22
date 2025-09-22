package day10;

class Product {
	protected String name;
	protected int price;

	
	public Product() {  }
	
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	// 상품추가 메서드
	public void insertProduct(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "[" + name + ":" + price + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}
