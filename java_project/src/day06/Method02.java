package day06;

public class Method02 {
	
	// 메서드 생성 위치
	/* 두 정수가 주어지면 두 수의 합을 리턴하는 메서드
	 * 매개변수 : 두정수 int num1, int num2
	 * 리턴타입 : int
	 */
	public int sum(int num1, int num2) {
		return num1 + num2;
	}
	
	/* 매개변수가 없는 케이스 /리턴타입도 없음. void
	 * 합을 출력
	 */
	public void sum3() {
		int num1 = 20;
		int num2 = 30;
		System.out.println(num1 + num2);
	}
	
	/* 매개변수는 없고 리턴타입은 있는 케이스
	 *  */
	public int sum4() {
		int num1 = 20;
		int num2 = 30;
		return num1 + num2;
	}
	
	/* 두 정수가 주어지면 투수의 합을 출력하는 메서드
	 * 매개변수 : 매개변수 : 두정수 int num1, int num2
	 * 리턴타입 : void
	 */
	public void sum2(int num1, int num2) {
		// 메서드 내부에서 다르 ㄴ메서드를 호출할 수 있음.
		int sum = sum(10,20);
		System.out.println(num1 + num2);
	}
	
	
	public static void main(String[] args) {
		Method02 me = new Method02();
		int hap = me.sum(1000, 2345);
		System.out.println(hap);
		me.sum2(100,200);
		me.sum3();
		int s4 = me.sum4();
		System.out.println(s4);
		
	}
	
	

}
