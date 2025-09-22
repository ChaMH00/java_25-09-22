package day12;



public class CustomerMain {

	public static void main(String[] args) {
		// 백화점 고객
		/* - 일반 고객 / Gold 고객(할인) / VIP 고객(할인)
		 * 
		 * 고객 => Customer
		 * - 멤버변수 :
		 * 고객ID : int cutomerID
		 * 고객이름 : String customerName
		 * 고객등급  : String customerGrade
		 * 보너스포인트 : int bonusPoint
		 * 적립비율 : double bonusRatio
		 * 
		 * - 기본 customerGrade = Silver
		 * - bonusRatio = 0.01 => 구매금액의 1% 적립
		 * 
		 * - 메서드
		 * 1. 보너스 적립 계산 메서드 (calcPrice)
		 * - 구매금액의 적립 보너스를 계산 => bonusPoint 구매시 적립 누적
		 * - 보너스 적립, 할인여부도 체크해서 구매 금액을 리턴
		 * 
		 * 2. 출력메서드
		 * - 홍길동 님은 VIP고객이며, 현재 보너스포인트는 1000점 입니다.
		 * - 전담 상담사는 짱구이고, 번호는 1111 입니다. <- VIP만
		 * 
		 * 등급
		 * Silver(기본) / Gold / VIP
		 * - Silver 등급
		 * - 제품을 구입할 떄 0% 할인 / 보너스 포인트는 1% 적립
		 * - GOLD 등급
		 * - 제품을 구입할 떄 10% 할인 / 보너스 포인트는 2% 적립
		 * - VIP 등급
		 * - 제품을 구입할 떄 10% 할인 / 보너스 포인트는 3% 적립
		 * - 전담 상담사를 멤버변수에 추가(agentName, agentNum)
		 * 
		 * Customer => Silver
		 * 
		 * GoldCustomer extends Customer{
		 * 		기본 메서드 오버라이딩 해서 사용
		 * }
		 * 
		 * VIPCustomer extends Customer{
		 * 		추가 + 기본메서드 오버라이딩 해서 사용
		 * }
		 * 
		 * */
		// 고객 10명을 추가
		Customer[] customerList = new Customer[10];
		
		customerList[0] = new Customer(1111, "홍길동");
		customerList[1] = new GoldCustomer(2222, "이순신");
		customerList[2] = new VIPCustomer(3333, "이영이", 1001, "영이");
		customerList[3] = new Customer(4444, "김짱구");
		customerList[4] = new GoldCustomer(5555, "김짱아");
		customerList[5] = new VIPCustomer(6666, "흰둥이", 1002, "영수");
		customerList[6] = new Customer(7777, "떡볶이");
		customerList[7] = new GoldCustomer(8888, "김길동");
		customerList[8] = new VIPCustomer(9999, "이길동",1001, "영이");
		customerList[9] = new Customer(1000, "노길동");
		
		System.out.println("--할인율과 포인트 계산 출력--");
		
		int price = 100000;
		for(int i=0; i<customerList.length; i++) {
			int salePrice = customerList[i].calcPrice(price);
			System.out.println(customerList[i].getCustomerName() +
					"고객님 금액:" + salePrice+" / 보너스포인트 "+customerList[i].bonusPoint);
		}
		price = 50000;
		for(int i=0; i<customerList.length; i++) {
			int salePrice = customerList[i].calcPrice(price);
			System.out.println(customerList[i].getCustomerName() +
					"고객님 금액:" + salePrice+" / 보너스포인트 "+customerList[i].bonusPoint);
		}
		System.out.println();
		System.out.println("--고객 정보 리스트--");
		for(int i=0; i<customerList.length; i++) {
			customerList[i].customerInfo();
		}
		
		// 다운캐스팅 사용 예시,
		// agentNum = 1001 (영이) 퇴사 => 1003 (철이)
		System.out.println("--- VIP 고객 상담사 정보 변경 ---");

		for (int i = 0; i < customerList.length; i++) {
			Customer c = customerList[i];
			if(c instanceof VIPCustomer) {
				// VIPCustomer 객체가 맞다면...
				VIPCustomer vip = (VIPCustomer)c;
				if(vip.getAgentNum() == 1001)  {
					vip.setAgentNum(1003);
					vip.setAgentName("철이");
				}
			}
		}
		System.out.println();
		System.out.println("--VIP 고객 정보 리스트--");
		for(int i=0; i<customerList.length; i++) {
			if(customerList[i] instanceof VIPCustomer) {
				customerList[i].customerInfo();
			}
//			if(customerList[i].customerGrade.equals("Gold")) {
//			customerList[i].customerInfo();
//			}
		}
		
	}

}
//
//class Customer{
//	int customerID; //고객ID
//	String customerName; //고객이름
//	String customerGrade; //고객등급
//	int bonusPoint; //보너스포인트
//	double bonusRatio; //적립비율
//	
//	
//	public Customer() {
//		this.customerGrade = "Silver";
//		this.bonusRatio = 0.01;
//	}
//
//	public Customer(int customerID, String customerName) {
//		this();
//		this.customerID = customerID;
//		this.customerName = customerName;
//	}
//
//
//	public int calcPrice(int price) {
//	    this.bonusPoint += (int)(price * this.bonusRatio);
//	    return price; 
//	}
//	
//	public void print() {
//		System.out.println(customerName + " 님은" + customerGrade + "고객이며, "
//					+ "현재 보너스포인트는" + bonusPoint+"점 입니다.");	
//	}
//	 
//}
//
//class GoldCustomer extends Customer {
//
//	public GoldCustomer(int customerID, String customerName) {
//		this.customerGrade = "Gold";
//		this.bonusRatio = 0.02;
//	}
//	
//	
//	@Override
//	public int calcPrice(int price) {
//		int discountPrice = (int)(price * 0.9); 
//		this.bonusPoint += (int)(price *  this.bonusRatio);
//		return discountPrice;
//	}
//	
//}
//
//class VIPCustomer extends Customer {
//	private String agentName = "Hong";
//	private int agentNum = 1111;
//	
//	
//	public VIPCustomer(int customerID, String customerName, String agentName, int agentNum) {
//		super(customerID, customerName);
//		this.customerGrade = "VIP";
//		this.bonusRatio = 0.03;
//		this.agentName = agentName;
//		this.agentNum = agentNum;
//	}
//	
//	@Override
//	public int calcPrice(int price) {
//		int discountPrice = (int)(price*0.9);
//		this.bonusPoint += (int)(price * this.bonusRatio);
//		return discountPrice;
//	}
//	
////	2. 출력메서드
////	 * - 홍길동 님은 VIP고객이며, 현재 보너스포인트는 1000점 입니다.
////	 * - 전담 상담사는 짱구이고, 번호는 1111 입니다. <- VIP만
//	@Override
//	public void print() {
//		super.print();
//		System.out.println("전담 상담사는 "+agentName+"이고, " +"번호는 "+agentNum +" 입니다.");
//	}
//}























