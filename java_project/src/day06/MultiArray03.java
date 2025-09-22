package day06;

import java.util.Scanner;

public class MultiArray03 {

	public static void main(String[] args) {
		/* 성적표
		 * 테스트 참가인원 > 3
		 * 이름		국어		영어		수학		합계		평균		등수 \t
		 * hong		89		83		89		00		00		00
		 * kim		89		83		89		00		00		00
		 * lee		89		83		89		00		00		00
		 */
//		Scanner sc = new Scanner(System.in);
//		System.out.println("참가인원을 입력하세요: ");
//		int person = sc.nextInt();
//		sc.nextLine();	
//		
//		String[] namearr = new String[person];
//		int[][] numarr = new int[person][4];
//		double[] avgarr = new double[person];
//		int[] rankarr = new int[person];
//		
//		for(int i=0; i<person; i++) {
//			System.out.println((i+1) + "번쨰 참가자의 이름을 입력해주세요.");
//			namearr[i] = sc.nextLine();
//			
//			for(int j=0; j<3; j++) {
//				numarr[i][j] = (int)(Math.random()*101);
//			}
//		}
//		
//		int sum=0;
//		for(int i=0; i<person; i++) {
//			for(int j=0; j<3; j++) {
//				sum += numarr[i][j];
//			}
//			numarr[i][3] = sum;
//			avgarr[i] = (double) sum/3;
//			rankarr[i] = 1;
//		}
//		
//		for(int i=0; i<person; i++) {
//			for(int j=0; j<person; j++) {
//				if(numarr[i][3] < numarr[j][3]) {
//					rankarr[i]++;
//				}
//			}
//		}
//		
//		// 4. 최종 성적표 출력
////        System.out.println("------------------------------------------------------------------");
//        System.out.println("이름\t\t국어\t영어\t수학\t합계\t평균\t등수");
////        System.out.println("------------------------------------------------------------------");
//        
//        for (int i = 0; i < person; i++) {
//            // 이름과 과목 점수 출력
//            System.out.print(namearr[i] + "\t\t");
//            for (int j = 0; j < 3; j++) {
//                System.out.print(numarr[i][j] + "\t");
//            }
//            // 합계, 평균, 등수 출력
//            System.out.printf("%d\t%.2f\t%d\n", numarr[i][3], avgarr[i], rankarr[i]);
//        }
////        System.out.println("------------------------------------------------------------------");
//        
//        sc.close();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("테스트 참가인원 >");
		int tester = sc.nextInt(); //참가인원
		int subject = 3;
		
		String[] name = new String[tester];
		int[][] scores = new int[tester][subject];
		int[] totals = new int[tester];
		double[] avg = new double[tester];
		int[] ranking =new int[tester];
		
		//점수입력
		for(int i=0; i<tester; i++) {
			System.out.println((i+1)+"번쨰 이름>");
			name[i] = sc.next();
//			System.out.println(name[i]+"학생의 성적 (국어 영어 수학) >");
			for(int j=0; j<scores[i].length; j++) {
				// scores[i][j] = sc.nextInt(); //콘솔에서 직접 입력받기
				scores[i][j] = (int)(Math.random()*50)+50; //랜덤성적
				totals[i] += scores[i][j]; //합계계산
			}
			avg[i] = (double)totals[i]/subject;
		}
		
		//출력
		System.out.println("이름\t국어\t영어\t수학\t합계\t평균\t등수\t");
		for(int i=0; i<tester; i++) {
			System.out.print(name[i]+"\t");
			// 성적만 이차원 배열
			for(int j=0; j<scores[i].length; j++) {
				System.out.print(scores[i][j]+"\t");
			}
			System.out.print(totals[i]+"\t");
			System.out.printf("%.2f \t", avg[i]);
			
			// 순위
			int rank = 1;
			for(int r=0; r<tester; r++) {
				if(totals[i] < totals[r]) {
					rank++;
				}
			}
			ranking[i] = rank;
			System.out.print(ranking[i]+"\t");
			System.out.println();
		}
	}

}
