package day05;

import java.util.Arrays;

public class ArrayEx03 {

	public static void main(String[] args) {
		// 정수 배열[10] 생성 후
		// 1~10 저장 후 출력
		// 배열 번지는 0~9까지
		
		int[] arr = new int[5];
		for(int i=0; i<arr.length; i++) {
			arr[i] = i+1;
		}
		
//		for(int a : arr) {
//			System.out.println(a);
//		}
		// 값을 출력 for Arrays.toString()  배열을 문자열로 찍어낸다
		System.out.println(Arrays.toString(arr));
		
		// 교환에 필요한 랜덤 반지 추출 0~9		
		for(int i=0; i<arr.length; i++) {
			// 교환에 필요한 번지 추출
			int index = (int)(Math.random()*arr.length); // 정수형으로 뽑기 위해서*10 Math.random은 기본으로 0.0이상 ~ 1.0미만 까지의 실수
			// 교환
			int tmp = arr[i];
			arr[i] = arr[index];
			arr[index] = tmp;
			
		}
		System.out.println("-------------");
		System.out.println(Arrays.toString(arr));
		
		// [4, 1, 3, 2, 5]
		// 원래대로 정렬
		// 정렬 작은 수부터 정렬 => 오름차순
		// 큰수부터 정렬 => 내림차순
		// [4, 1, 3, 2, 5]
		// {1, 4, 3, 2, 5] - 1pass
		// [1, 2, 4, 3, 5] - 2pass
		// [1, 2, 3, 4, 5]
//		if(앞 > 뒤) {
//				교환
//	}
		for(int i=0; i<arr.length-1; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] > arr[j]) { // 오름차순
					int tmp = arr[i];
					arr[i] = arr[j];
					arr[j] = tmp;
					
				}
			}
		}
		System.out.println("-------------");
		System.out.println(Arrays.toString(arr));
		
	}

}
