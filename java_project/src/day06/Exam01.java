package day06;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		/* 숫자를 입력받아 입력받은 숫자의 합계와 평균을 출력
		 *  (0이나 -숫자를 입력하면 종료)
		 *  출력 : 3+5+4+8+9 0 = 합, 평균
		 */
//		Scanner sc = new Scanner(System.in);
//		
//		int num=0, sum=0, count=0;
//		// 출력 형식을 String으로 출력
//		String total="";
//		
//		do{
//			System.out.println("숫자입력(0또는 음수면 종료) > ");
//			num = sc.nextInt();
//			if(num > 0) {
//				sum = sum + num;
//				count++;
//				total = total.concat("+").concat(String.valueOf(num)); // +1+2+3
//			}
//		}while(num > 0);
//		
//		if(count==0) {
//			System.out.println("입력한 숫자가 없습니다.");
//		}else {
//			System.out.println("--계산식");
//			System.out.println(total.substring(1));
//			System.out.println("합계:"+sum+" / 평균:"+((double)sum/count));
//		}
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];
		int sum = 0;
		int count = 0;
		int num = 0; // 숫자를 초기화합니다.
		
		
		// 무한 루프로 입력받다가 종료 조건이 충족되면 break
		for (int i=0; i<arr.length; i++) {
			System.out.println("숫자를 입력하세요 (0이나 음수를 입력하면 종료): ");
			num = sc.nextInt(); // 반복문 안에서 새로운 숫자를 입력받습니다.
			
			if(num <= 0) {
				System.out.println("종료합니다.");
				break; // 0이나 음수면 즉시 반복문 종료
			}
			if(arr.length == count) {
				// 새 배열 생성 => arraycopy
				int[] newarr = new int[arr.length+3];
				System.arraycopy(arr, 0, newarr, 0, arr.length);
				arr = newarr; // 새배열을 기존 배열로 바꿔치기.
			}
			arr[count] = num;
			sum += num;
			count++;	
		}
		
		if(count==0) {
			System.out.println("입력한 숫자가 없습니다.");
		}else {
			System.out.println("--계산식---");
			for(int i=0; i<count-1; i++) {
				System.out.print(arr[i]+"+");
			}
			System.out.println(arr[count-1]);
			System.out.println("합계:"+sum+" / 평균:"+((double)sum/count));
		} // Scanner 객체는 사용 후 닫는 것이 좋습니다.
	}
}
