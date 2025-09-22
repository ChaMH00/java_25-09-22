package day05;

import java.util.Scanner;

public class ArrayEx01 {

	public static void main(String[] args) {
		// 파일명을 저장하고 있는 배열이 주어졌을 때
		// 검색어를 입력하면 해당 검색어를 포함하고 있는 파일을 출력
		// 검색 결과가 없다면 -> 일치하는 항목이 없습니다. 출력
		String[] fileName = {
				"이것이자바다.java", "java의정석.java", "Array.txt",
				"array.java", "String.png", "Stringmethod.jpg", 
				"ArrayMethod.java", "method.png", "javaMethod.jpg"
		};
		// 검색어 입력받기
		Scanner sc = new Scanner(System.in);
		System.out.print("검색어를 입력하세요: ");
		String search = sc.next();
        // 대소문자 구분 없이 검색 → 모두 소문자로 변환
		// 문자열 속에 단어가 포함되어 있는지 학인 -> contains
		// 소문자 변환 toLowerCase()
		
		// 3. 일치하는 개수 파악
		int count=0;
		for(int i=0; i<fileName.length; i++) {
			if(fileName[i].toLowerCase().contains(search.toLowerCase()));
			count++;
			}
		
		if(count==0) {
			System.out.println("일치하는 항목이 없습니다.");
		}else {
			System.out.println("----------");
			System.out.println("검색결과" + count + "개");
		}
	}

}

