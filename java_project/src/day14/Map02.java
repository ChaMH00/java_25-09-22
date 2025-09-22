package day14;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Map02 {
		// 강사님꺼 꼭 한번 더 보기
	public static void main(String[] args) {
		// 과목과 점수를 입력받아 map에 저장
		// 종료 키워드가 나올 때까지 반복 (1=계속 / 0=종료)
		// 출력 / 합계 / 평균
		// InputMissMatchException
		Scanner sc = new Scanner(System.in);
		
		Map<String, Integer> map = new HashMap<>();
		int key;
		
		do {
            System.out.println("과목을 입력해주세요.");
            String sub = sc.next();
            
            boolean scoreInputSuccess = false;
            int score = 0;

            // 점수 입력이 성공할 때까지 반복
            while (!scoreInputSuccess) {
                try {
                    System.out.println("점수를 입력해주세요.");
                    score = sc.nextInt();
                    scoreInputSuccess = true; 
                } catch (InputMismatchException e) {
                    System.out.println("숫자가 아닙니다. 다시 입력해주세요.");
                    sc.next(); 
                }
            }
            
            map.put(sub, score);

            System.out.println("계속 입력하시겠습니까?(1=계속 / 0=종료)");
            key = sc.nextInt();
            
        } while (key != 0);
		
		int sum = 0;
		for(String s : map.keySet()) {
			int value = map.get(s);
			sum += value;
			System.out.println(s+ ":" + map.get(s));
		}
		
		double avg = (double) sum / map.size();
		String formatavg = String.format("%.2f", avg);
		System.out.println("합계:"+sum);
		System.out.println("평균:"+formatavg);
		
		sc.close();
		
		
		
	}

}
