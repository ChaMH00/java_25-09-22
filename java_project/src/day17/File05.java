package day17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class File05 {

	public static void main(String[] args) throws IOException {
		// test.txt 파일을 읽어들여 map 저장
		/* 명단 출력 / 합계/ 평균 출력
		 * 점수가 80점 이상인 학생의 명단과 총 인원수 출력
		 * 
		 * 읽어들이는 파일은 모두 String
		 * 계산을 위해서는 변환이 필요
		 * Integer.parseInt()
		 * */
		Map<String, Integer> map = new HashMap<>();
		try(BufferedReader br = new BufferedReader(new FileReader
				("C:\\FullStack\\omr\\memo\\test.txt"))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(" ");
				
				String name = parts[0].trim();
				int score = Integer.parseInt(parts[1].trim());
				map.put(name, score);
			}
		}
		
		// 전체 명단 출력
		map.forEach((name, score) ->System.out.println(name + ":" + score)); 
		
		// 합계/평균
		System.out.println("--합계/평균 출력--");
		int sum = 0;
		for(int score : map.values()) {
			sum += score;
		}
		
		if (!map.isEmpty()) {
			double avg = (double) sum / map.size();
			String formatavg = String.format("%.2f", avg);
			System.out.println("합계:"+sum);
			System.out.println("평균:"+formatavg);
		}else {
			System.out.println("데이터가 없습니다.");
		}
		
		System.out.println("--80점 이상 학생 명단, 총 인원수--");
		int high80 = 0;
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			if (entry.getValue() >= 80) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
				high80++;
			}
		}
		System.out.println("총 인원수: " + high80 + "명");
	
		
	}
}


