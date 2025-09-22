package day15;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class SaleController {
	// 멤버변수로 메뉴에 대한 List
	private List<Sale<String, Integer>> menu = new ArrayList<>();
	// 멤버변수로 주문에 대한 List
	private List<Order<String, Integer>> order = new ArrayList<>();
	
//	1. 메뉴추가|2.메뉴보기|3.제품주문|4.주문내역보기|5.종료
//	public int menu(Scanner sc) {
//		System.out.println("--menu--");
//		System.out.println("1.메뉴추가|2.메뉴보기");
//		System.out.println("3.제품주문|4.주문내역보기");
//		System.out.println("5.종료");
//		System.out.println("menu > ");
//		return sc.nextInt();
//	}
//	
//	public void insertMenu(Scanner sc) {
//		System.out.println("메뉴>");
//		String name = sc.next();
//		System.out.println("가격>");
//		int price = sc.nextInt();
//	
//		if(menu.contains(new Sale<String, Integer>(name, price))) {
//			System.out.println("이미 있는 메뉴입니다.");
//			return;
//		}
//		menu.add(new Sale<String, Integer>(name, price));
//		System.out.println("메뉴가 추가되었습니다.");
//	}
//	
//	public void printMenu() {
//		System.out.println("---메뉴목록---");
//		for(Sale s: menu) {
//			s.printInfo();	
//		}
//		System.out.println("----------------");
//	}
//	
//	public void Order(Scanner sc) {
//		printMenu();
//		System.out.println("메뉴를 선택해주세요");
//		int menuNo = sc.nextInt();
//		if(menuNo < 1 || menuNo > menu.size()) {
//			System.out.println("잘못된 메뉴입니다.");
//			return;
//		}
//		
//		System.out.println("수량 >");
//		int cnt = sc.nextInt();
//		Sale<String, Integer> selectedSale = menu.get(menuNo -1);
//		Order<String, Integer> newOrder = new Order<>(selectedSale.getMenu(), selectedSale.getPrice(), cnt);
//		order.add(newOrder);
//		System.out.println("주문이 완료되었습니다.");
//	}
//	
//	public void printOrder() {
//		System.out.println("주문내역");
//		int totalAmount = 0;
//		
//		if(order.isEmpty()) {
//			System.out.println("주문 내역이 없습니다.");
//			return;
//		}
//		
//		for(Order<String, Integer> o : order) {
//			System.out.println(o.toString());
//			totalAmount += o.getTotal();
//		}
//		System.out.println("-----------------");
//		System.out.println("총 결재 금액 : " +totalAmount + "원");
//	}

	public void addMenu() {
		// 메뉴 미리 추가
		menu.add(new Sale<String, Integer>("김밥", 4500));
		menu.add(new Sale<String, Integer>("라면", 5000));
		menu.add(new Sale<String, Integer>("떡볶이", 6000));
		menu.add(new Sale<String, Integer>("음료수", 2000));
		
	}
	public void add(Scanner scan) {
		// 메뉴 추가
		System.out.println("메뉴 > ");
		String menu = scan.next();
		System.out.println("가격 >");
		int price = scan.nextInt();
		
		// 객체 생성 후 추가
		Sale<String, Integer> s = new Sale<String, Integer>(menu, price);
		this.menu.add(s);
		System.out.println("메뉴 추가 완로!");
	}

	public void print() {
		// 메뉴 출력
		int cnt = 1;
		System.out.println("--전체메뉴출력--");
		for(Sale s : menu) {
//			sum += s.getPrice();  // Sale<형 정하기 String, Integer> 가 없으면 아래 s.getPrice()앞에서 형을 정해줘야함(int)이것처럼
			System.out.println(cnt+"."+s);
			cnt++;
		}
		
	}

	public void order(Scanner scan) {
		// 주문	
		/* 메뉴와 수량을 입력받아 menuList에서 메뉴의 가격을 찾아와
		 * order 메뉴 / 수량 total 값을 저장
		 * */
		print();
		System.out.println("-------------------------");
		System.out.println("주문메뉴 > ");
		int manuNum = scan.nextInt();
		System.out.println("수량 > ");
		int count = scan.nextInt();
		
		Sale<String, Integer> s = menu.get(manuNum-1);
		Order<String, Integer> o = new Order<String, Integer>(s, count);
		order.add(o);
		System.out.println("주문완료!");
	}

	public void orderprint(Scanner scan) {
		// 주문 출력
		// 메뉴 출력
		int cnt = 1, sum=0;
		System.out.println("--전체메뉴출력--");
		for(Order o : order) {
//		sum += s.getPrice();  // Sale<형 정하기 String, Integer> 가 없으면 아래 s.getPrice()앞에서 형을 정해줘야함(int)이것처럼
			System.out.println(cnt+"."+o);
			sum += o.getTotal();
			cnt++;
		}
		System.out.println("--------------------");
		System.out.println("전체 주문 금액 : "+ sum);
		System.out.println();
	}

	
}
