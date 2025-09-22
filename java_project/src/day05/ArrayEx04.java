package day05;

import java.util.Arrays;
import java.util.Collections;

public class ArrayEx04 {

	public static void main(String[] args) {
		// 10개 짜리 정수 배열 => 1~100까지의 랜덤수 저정 => 출력
		// 오름차순 정렬 후 출력
		//int arr[] = new int[10];
		Integer[] arr = new Integer[10];
		for(int i=0; i<arr.length; i++) {
			arr[i] = (int)(Math.random()*100)+1;
		}
		System.out.println("---정렬전---");
		System.out.println(Arrays.toString(arr));
		
		// 오름차순 정렬
//		for(int i=0; i<arr.length-1; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[i] > arr[j]) {
//					int tmp = arr[i];
//					arr[i] = arr[j];
//					arr[j] = tmp;
//				}
//			}
//		}
		Arrays.sort(arr); //오름차순
		System.out.println("---오름차순 정렬후---");
		System.out.println(Arrays.toString(arr));
		
		// 내림차순 정렬 => 기본자료형의 배열로는 불가능. => Object
		Arrays.sort(arr, Collections.reverseOrder());
//		for(int i=0; i<arr.length-1; i++) {
//			for(int j=i+1; j<arr.length; j++) {
//				if(arr[i] < arr[j]) {
//					int tmp = arr[i];
//					arr[i] = arr[j];
//					arr[j] = tmp;
//				}
//			}
//		}
		System.out.println("---내림차순 정렬후---");
		System.out.println(Arrays.toString(arr));
		
	}

}
