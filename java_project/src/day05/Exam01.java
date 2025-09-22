package day05;

import java.util.Arrays;
import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		/* 야구게임
		 * 컴퓨터가 랜덤으로 3자리의 숫자를 생성
		 * (각 자리의 수는 0~9)(중복 불가능)
		 * => 배열로 저장 (랜덤)(중복 불가능)
		 * 유저가 3자리를 맞추는 게임.
		 * 자리와 숫자가 같이 일치하면 strike
		 * 자리는 불일치 숫자만 일치하면 ball
		 * 자리도 숫자도 안맞으면 out
		 * 
		 * ex) com: 1 2 3
		 * user : 1 5 9 => 1 s
		 * user : 2 5 8 => 1 b
		 * user : 7 8 9 => out
		 * user : 1 9 5 => 1 s
		 * user : 1 2 8 => 2 s
		 * user : 1 3 2 => 1 s 2 b
		 * user : 1 2 3 => 3 s 정답!!
		 */
		int[] comNum = new int[3];
		int[] userNum = new int[3];
		
		for(int i=0; i<comNum.length; i++) {
			comNum[i] = (int)(Math.random()*10);
			
			for(int j=0; j<i; j++) {
				if(comNum[i] == comNum[j]) {
					i--;
					break;
				}
			}
		}
		System.out.println("컴퓨터의 숫자: " + Arrays.toString(comNum));
		
		
		Scanner sc = new Scanner(System.in);
		int strike = 0;
		int ball = 0;
		
		do {
			System.out.print("세 자리 숫자를 입력하세요 :");
			String input = sc.nextLine();
			
			// 입력값이 숫자인지, 3자리인지 검사
			String[] parts = input.split(" ");
			if (parts.length != 3) {
				System.out.println("잘못된 입력입니다. 세 자리 숫자를 공백으로 구분하여 입력해주세요.");
				continue; // 다시 반복문의 처음으로 돌아감
			}
			
			try {
				for (int i = 0; i < 3; i++) {
					userNum[i] = Integer.parseInt(parts[i]);
				}
			} catch (NumberFormatException e) {
				System.out.println("잘못된 입력입니다. 숫자를 입력해주세요.");
				continue; // 다시 반복문의 처음으로 돌아감
			}
			
			// 스트라이크와 볼 초기화
			strike = 0;
			ball = 0;
		
		for(int i=0; i<3; i++) {
			if(userNum[i] == comNum[i]) {
				strike++;
			}
		}
		
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				// 숫자는 일치하지만 자리가 다를 때 (i != j)
				// 그리고 스트라이크가 아닌 경우만 볼로 계산
				if(userNum[i] == comNum[j] && i != j) {
					ball++;
				}
			}
		}
		
		
		if (strike == 3) {
			System.out.println("정답!");
		}else if(strike == 0 && ball == 0) {
			System.out.println("OUT");
		}else {
			System.out.println(strike + "S" + ball + "B");
		}
		
		} while(strike != 3);
		
		sc.close();
	}
}


