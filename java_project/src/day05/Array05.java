package day05;

import java.util.Arrays;
import java.util.Scanner;

public class Array05 {

	public static void main(String[] args) {
		// 10개의 숫자 값을 가지는 배열 생성
		// 1~50까지의 랜덤 수를 배열에 저장 => 출력
		// 최대, 최소, 합계, 평균 출력
		/*
		//1. 배열생성
		int[] arr = new int[10];
		
		//2. 배열에 랜덤값을 저장 => 배열의 수만큼
		int sum = 0, max =0, min = 51;
		for(int i= 0; i<arr.length; i++) {
			arr[i] = (int)(Math.random()*50)+1;
			sum += arr[i];
//			max = Math.max(max,  arr[i]);
//			min = Math.min(min,  arr[i]);
			if(max < arr[i]) {
				max=arr[i];
			}
			if(min > arr[i]) {
				min = arr[i];
			}
		}
		
		// 4. 출력
		for(int a : arr) {
			System.out.print(a+" ");
		}
		System.out.println();
		System.out.println("sum:"+sum+" avg:"+((double)sum/arr.length));
		System.out.println("max:"+max+" min:"+min);
		*/
		
		int[] comNum = new int[3];
		int[] userNum = new int[3];
		
		Scanner sc = new Scanner(System.in);
		
		// comNum를 중복없이 생성(랜덤)
		for(int i=0; i<comNum.length; i++) {
			comNum[i] = (int)(Math.random()*10); //0~9
			// 배열에 중복값이 있는지 확인
			for(int j=0; i<i; i++) {
				if(comNum[i] == comNum[j]) {
					i--;
					break;
				}
			}
		}
		System.out.println(Arrays.toString(comNum));
		//userNum를 String으로 받아서 배열로 split으로 나눠서 저장
		// 숫자로 변환하여 저장
		while(true) {
			// userNum 입력
			System.out.println("tntwkdlqfur>");
			String myNum = sc.next();
			// 한글자씩 나누어 배열에 저장
			String[] myNumStr = myNum.split("");//한글자씩 잘라 배열로 리턴
			for(int i=0; i<myNumStr.length; i++) {
				// 문자를 숫자로 변환
				userNum[i] = Integer.parseInt(myNumStr[i]);
			}
			System.out.println(Arrays.toString(userNum));
			
			//비교
			int stk=0, ball=0;
			for(int i=0; i<comNum.length; i++) {
				for(int j=0; j<userNum.length; j++) {
					if((comNum[i] == userNum[j]) && i==j) {
						// 값도 같고 위치도 같다면 스트라이크 하나증가
						stk++;
					}else if((comNum[i] == userNum[j]) && i != j) {
						//값만 같다면...
						ball++;
					}
				}
			}
			//출력
			if(stk == 0 && ball == 0) {
				System.out.println("out");
			}else {
				System.out.println("> " + stk + "s " + ball + "b");
			}
			
			if(stk==3) {
				System.out.println("정답!!");
				break;
			}
		}
	}

}
