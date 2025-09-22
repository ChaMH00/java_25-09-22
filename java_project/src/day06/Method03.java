package day06;

public class Method03 {
	// 메서드 정의
	// 기능을 정의하는 역할 (함수)
	// 접근제어자 (public : 누구나 접근가능.) 리턴타입 메서드명(매개변수) {
	// 구현;
	// }
	// - 리턴타입 : 기능을 구현 한 후 결과로 반환할 값
	// - 매개변수 : 기능을 구현하기 위해서 외부에서 필요한값을 전달
	// - 메서드명 : 의미있게 소문자로 작성

	
	
	// 두 정수의 합을 리턴하는 메서드
	public int sum(int num1, int num2) {
		return num1 + num2;
	}
	// 두 정수의 차를 리턴하는 메서드
	public int sub(int num1, int num2) {
		return num1 - num2;
	}
	// 두 정수의 곱을 리턴하는 메서드
	public int mul(int num1, int num2) {
		return num1 * num2;
	}
	// 두 정수의 / 을 리턴하는 메서드 (double)
	public double div(int num1, int num2) {
		if (num2 == 0) {
			return -9999999;
		}
		return (double) num1 / num2;
	}
	// 두 정수의 %를 리턴하는 메서드
	public double mod(int num1, int num2) {
		if (num2 == 0) { 
			return -9999999;
		}
		return num1 % num2;
	}
	
	public static void main(String[] args) {
		// + - * / % 기능을 하는 메서드를 생성
		// main에서 호출 => 출력
		// 두수의 + - * / %의 결과를 메서드를 호출하여 출력
		Method03 m3 = new Method03();
		
		//다른 클래스에서 생성한 메서드 호출
		Method02 m2 = new Method02();
		int s = m2.sum(100, 200);
		System.out.println(s);
		
		int num1 = 10, num2 = 0;
		// +
		int sum = m3.sum(num1, num2);
		System.out.println(sum);
		// -
		int sub = m3.sub(num1, num2);
		System.out.println(sub);
		// *
		int mul = m3.mul(num1, num2);
		System.out.println(mul);
		// /
		double div = m3.div(num1, num2);
		if(div == -9999999) {
			System.out.println("피연산자가 0일수 없습니다.");
		}else {
			System.out.println(div);
		}
		// %
		double mod = m3.mod(num1, num2);
		if(mod == -9999999) {
			System.out.println("피연산자가 0일수 없습니다.");
		}else {
			System.out.println(mod);
		}
		
		
	}

}
