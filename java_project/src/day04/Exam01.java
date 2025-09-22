package day04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 가위바위보 게임
		/* 
		 * 컴퓨터와 유저가
		 */
	String choice[]= { "가위", "바위", "보" };
	
	System.out.println("가위 바위 보 게임 시작");
	int comNum = (int)(Math.random()*3); //012
	System.out.println("컴퓨터 결정 완료!!" + comNum + " " +choice[comNum]);
	
	Scanner scan = new Scanner(System.in);
	System.out.println("가위(0) 바위(1) 보(2) 중 선택 >");
	int myNum = scan.nextInt();
	
	System.out.println("user 결정 완료!!" + myNum + " " +choice[myNum]);
	
	// 승패 비교
	if(myNum < 0 || myNum > 2) {
		System.out.println("입력오류 입니다.");
		return;
	}
	String result="";
	
	if(comNum == myNum) {
		result = "무승부";
	}else {
		if(myNum == 0) { // 가위
			result = (comNum == 2)? "승" : "패";
		}else if(myNum == 1) { //바위
			result = (comNum == 0)? "승" : "패";
		}else {
			result = (comNum == 1)? "승" : "패";
		}
	}
	
	// 풀력
	System.out.println("Com("+choice[comNum]+") / User("+choice[myNum]+") => " +result);
	
	}

}
