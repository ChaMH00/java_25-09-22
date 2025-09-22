package day06;

import java.util.Scanner;

public class MethodEx01 {
	
	// num1, num2, 연산결과, 연산자(String) 값을 매개변수로 받아
	// System.out.println(num1+"+"+num2+"="+sum);
	// 모양으로 출력하는 메서드를 생성
	// 메서드형 : print
	// 매개변수의 순서는 상관 없음
	public void print(int num1, int num2, int result, String s) {
//		System.out.printf("%d %s %d = %d\n", num1, s, num2, result);
		if(result == -9999999 && (s.equals("/") || s.equals("%"))) {
			System.out.println("0으로 나눌수 없습니다.");
			return;
		}
		System.out.println(num1+s+num2+"="+result);
	}
	
	// 메서드 오버로팅 : 같은 기능을 하는 이름이 같은 메서드를 여러개 정의하는 것.
	// 메서드 오버로딩의 조건 : 매개변수의 타입이 다르거나, 매개변수의 개수가 달라야 함.
	// result 값이 double일 경우
	public void print(int num1, int num2, double result, String s) {
//		System.out.printf("%d %s %d = %.2f\n", num1, s, num2, result);
		if(result == -9999999 && (s.equals("/") || s.equals("%"))) {
			System.out.println("0으로 나눌수 없습니다.");
			return;
		}
		System.out.println(num1+s+num2+"="+result);
	}

	public static void main(String[] args) {
		/* 계산기 만들기
		 * --menu--
		 * 1.덧셈|2.뺄셈|3.곱셈|4.나눗셈|5.나머지|6.종료
		 * >> 메뉴선택 > 1
		 * >> 숫자 입력(두 정수) > 1 5
		 * >> 결과 : 1 + 5 = 6
		 * 
		 * 뎃셈, 뺼셈, 곱셈, 나눗셈, 나머지는 Method03에서 만든 메서드를 호출
		 * 
		 */
//		Method03 m3 = new Method03();
//		Scanner sc = new Scanner(System.in);
//		int menu = 0;
//
//		do {
//			System.out.println("--menu--");
//			System.out.println("1.덧셈|2.뺄셈|3.곱셈|4.나눗셈|5.나머지|6.종료");
//			System.out.println("메뉴선택 > ");
//			menu = sc.nextInt();
//			
//			if(menu == 6) {
//				System.out.println("시스템을 종료합니다");
//				return;
//			}
//			if(menu < 1 || menu > 6) {
//				System.out.println("잘못된 메뉴입니다. 다시 선택해주세요.");
//				continue; //다음 반복으로 넘어가서 메뉴를 다시 보여줌.
//			}
//			
//			System.out.println("두 정수를 입력해주세요. : ");
//			int num1 = sc.nextInt();
//			int num2 = sc.nextInt();
//			
//			if(menu == 1) {
//				int result = m3.sum(num1, num2);
//				System.out.printf("결과 : %d + %d = %d\n", num1, num2, result);
//			}else if(menu == 2) {
//				int result = m3.sub(num1, num2);
//				System.out.printf("결과 : %d - %d = %d\n", num1, num2, result);
//			}else if(menu == 3) {
//				int result = m3.mul(num1, num2);
//				System.out.printf("결과 : %d * %d = %d\n", num1, num2, result);
//			}else if(menu == 4) {
//				double result = m3.div(num1, num2);
//				if (num2 == 0) {
//					System.out.println("피산자가 0이 될수없습니다.");continue;
//				}
//				System.out.printf("결과 : %d / %d = %.2f\n", num1, num2, result);
//			}else if(menu == 5) {
//				double result = m3.mod(num1, num2);
//				if(num2 == 0) {
//					System.out.println("피산자가 0이 될수없습니다.");continue;}
//				System.out.printf("결과 : %d %% %d = %.2f\n", num1, num2, result);
//			}
//			
//		}while(true);
		// Method03의 클래스에 있는 메서드를 사용하기 위해서는 클래스의 객체화를 해야함. 객체 = instance(인스턴스)
		// 객체로 생성하는 키워드 new
		Method03 m3 = new Method03();
		MethodEx01 ex01 = new MethodEx01();
		// 메서드 호출  객체명.메서드명(매개변수)
		Scanner sc = new Scanner(System.in);
		int menu = 0;
		do {
			System.out.println("--menu--");
			System.out.println("1.덧셈|2.뺄셈|3.곱셈|4.나눗셈|5.나머지|6.종료");
			System.out.println(">> 선택 >");
			menu = sc.nextInt();
			
			int num1=0, num2=0;
			
			if(menu == 6) {
				System.out.println("종료합니다.");
				break;
			}
			
			if(menu < 6 && menu > 0) {
				System.out.println("연산할 두 수 입력>");
				num1 = sc.nextInt();
				num2 = sc.nextInt();
			}
			switch(menu) {
			case 1 :
				int sum = m3.sum(num1, num2);
				ex01.print(num1, num2, sum, "+");
				break;
			case 2 :
				int sub = m3.sub(num1,  num2);
				ex01.print(num1, num2, sub, "-");
				break;
			case 3 :
				int mul = m3.mul(num1,  num2);
				ex01.print(num1, num2, mul, "*");
				break;
			case 4 :
				double div = m3.div(num1,  num2);
//				if(div == -9999999) {
//					System.out.println("0으로 나눌수 없습니다.");
//				}else {
					ex01.print(num1, num2, div, "/");
//					System.out.println(num1+"/"+num2+"="+div);
//				}
				break;
			case 5 :
				double mod = m3.mod(num1,  num2);
//				if(mod == -9999999) {
//					System.out.println("0으로 나눌수 없습니다.");
//				}else {
					ex01.print(num1, num2, mod, "%");
//				}
				break;
			case 6 : System.out.println("종료합니다.");
				break;
				default:
					System.out.println("잘못된 메뉴입니다.");
			}
		}while(menu != 6);
		
		sc.close();
		
		
	}

}
