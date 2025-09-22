package day07;

import day06.Method03;

public class MethodEx02 {
	
	public void printArray(int[] arr) {
		System.out.println("배열 출력 : ");
		for(int i: arr) {
			System.out.println(i + " ");
		}
		System.out.println();
	}
	
	// 2. 배열을 받아 배열을 오름차순으로 정렬하는 메서드
	// 매개변수 : 배열 => int[] arr
	// 리턴타입 : void
	public void sortArray(int[] arr) {
		for(int i=0; i<arr.length-1; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i] > arr[j]) {
				//교환
				int tmp =arr[i];
				arr[i] = arr[j];
				arr[j] = tmp;
				}
			}
		}
	}
			
	// 3. 배열을 받아 배열의 합계와, 평균 최대, 최소를 출력하는 메서드
	// 매개변수 : 배열 => int[] arr
	// 리턴타입 : void
	public void totalPrint(int[] arr) {
		int sum = 0;
		int max = arr[0];
		int min = arr[0];
		for(int i=0; i<arr.length; i++) {
			sum += arr[i];
			max = Math.max(max,  arr[i]);
			min = Math.min(min, arr[i]);
		}
		System.out.println("합계:"+sum+" / 평균:"+((double)sum/arr.length)+
							" / 최대:"+max+" / 최소:"+min);		
	}
	
	public static void main(String[] args) {
		int[] arr = {23,56,87,23,35,45,63,34,57};
		
		// 메서드 생성
		// 1. 배열을 받아 배열을 출력하는 메서드
		// 2. 배열을 받아 배열을 오름차순으로 정렬하는 메서드
		// 3. 배열을 받아 배열의 합계와, 평균, 최대, 최소를 출력하는 메서드
		MethodEx02 me2 = new MethodEx02();
        
        // 1. 배열 출력 메서드 호출
        System.out.println("--배열 출력--");
        me2.printArray(arr);
        
        // 2. 배열 정렬 메서드 호출
        me2.sortArray(arr);
        
        System.out.println("--- 정렬 후 배열 ---");
        me2.printArray(arr);
        
        // 3. 배열 통계 메서드 호출
        System.out.println("--통계출력--");
        me2.totalPrint(arr);
        
        // makeRandom 메서드 호출 배열 생성
        // 출력 => 정렬 => 출력
        Method06 m6 = new Method06();
        // System.out.println("-Method06에서 생성한 makeRandom");
        int[] arr2 = m6.makeRandom();
//      System.out.println(Arrays.toString(arr2));
        me2.printArray(arr2);
        me2.sortArray(arr2);
//        System.out.println(Arrays.toString(arr2));
        me2.printArray(arr2);;
        
        // day06 패키지에 있는 MEthod03 클래스 => sum method 호출
        Method03 m3 = new Method03();
        m3.sum(10, 20);
        

	}

}
