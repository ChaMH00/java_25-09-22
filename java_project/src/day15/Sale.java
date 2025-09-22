package day15;

import java.util.Objects;

public class Sale<K,V> {
	private K menu; //String
	private V price; // int
	
	public Sale() {}

	public Sale(K menu, V price) {
		super();
		this.menu = menu;
		this.price = price;
	}

	public K getMenu() {
		return menu;
	}

	public void setMenu(K menu) {
		this.menu = menu;
	}

	public V getPrice() {
		return price;
	}

	public void setPrice(V price) {
		this.price = price;
	}

	public void printInfo() {
		System.out.println(menu + ":" + price);
	}
	
	@Override
	public String toString() {
		return menu +  ":" + price;
	}

	@Override
	public int hashCode() {
		return Objects.hash(menu, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Sale other = (Sale) obj;
		return Objects.equals(menu, other.menu) && Objects.equals(price, other.price);
	}
	
	
	
	
}
