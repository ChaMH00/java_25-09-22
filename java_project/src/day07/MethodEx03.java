package day07;

public class MethodEx03 { 
/*
	// 1. 배열을 매개변수로 받아 랜덤수를 채워주는 메서드
	public int[] numRandom(int[] arr, int size) {
		int i=0;
		while(i < size) {
			int randomNum = (int)(Math.random()*45)+1;
			if( !checkDup(arr, randomNum, i)) {
				arr[i] = randomNum;
				i++;
			}
		}
		return arr;
	}
	// 1-1. 중복확인 메서드
	// arr: 확인할 배열, num: 새로운 숫자, count: 현재까지 채워진 배열의 개수
	public boolean checkDup(int[] arr, int num, int count) {
	    for (int i = 0; i < count; i++) {
	        if (arr[i] == num) {
	            return true; // 중복이 발견되면 true 반환
	        }
	    }
	    return false; // 중복이 없으면 false 반환
	}
	
	// 2. 배열을 출력하는 메서드
	// user : 1 2 3 4 5 6
	// 당첨  : 1 2 3 4 5 6 [7]
	public void printArray(String title, int[] arr) {
	    System.out.print(title + ": ");
	    for(int num : arr) {
	        System.out.print(num + " ");
	    }
	    System.out.println();
	}
	// 3. 당첨을 확인하는 메서드
	public void check(int[] user, int[] lotto) {
		int cnt = 0;
		boolean bonusMatch = false;
		for(int i=0; i<6; i++) {
			for(int j=0; j<6; j++) {
				if(user[i] == lotto[j]) {
					cnt++;
				}
			}
		}
		for(int num : user) {
			if(num == lotto[6]) { //lotto 배열의 7번쨰(인덱스 6)가 보너스 번호
				bonusMatch = true;
				break;
			}
		}
		if(cnt==6) {
			System.out.println("1등 당첨을 축하드립니다!");
		} else if(cnt == 5 && bonusMatch) {
			System.out.println("2등 당첨을 축하드립니다!");
		} else if(cnt==5) {
			System.out.println("3등 당첨을 축하드립니다!");
		} else if(cnt==4) {
			System.out.println("4등 당첨을 축하드립니다!");
		} else if(cnt==3) {
			System.out.println("5등 당첨을 축하드립니다!");
		} else {
			System.out.println("다음 기회에...");
		}
}
*/
	
	// 1. 배열을 매개변수로 받아 랜덤수를 채워주는 메서드
	// 매게변수 : 배열 => int[] arr
	// 리턴타입 : 없음 => void
	public void randomArray(int[] arr) {
		int cnt=0;
		while(cnt < arr.length) {
			int random = (int)(Math.random()*45)+1;
			if(!isContains(arr, random)) {
				arr[cnt] = random;
				cnt++;
			}
		}
	}
	// 1-1. 중복 확인 메서드
	// 배열과 random값을 매개변수로 받아 배열에 랜덤값이 존재하면 true / false
	// 매개변수 : 배열, 랜덤값 => int[] arr, int random
	// 리턴타입 : boolean
	public boolean isContains(int[] arr, int random) {
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == random) {
				return true;
			}
		}
		return false;
	}
	
	// 2. 배열을 출력하는 메서드
	// user : 1 2 3 4 5 6
	// 당첨  : 1 2 3 4 5 6 [7]
	public void printArray(int[] arr) {
		for(int i=0; i<6; i++) {
			System.out.print(arr[i]+" ");
		}
		if(arr.length == 7) {
			System.out.print("["+arr[arr.length-1]+"]");
		}
		System.out.println();
	}
	// 3. 당첨을 확인하는 메서드
	// 매개변수 : 배열 2개 => int[] user, int[] lotto
	public void lottoRank(int[] user, int[] lotto) {
		// user / lotto의 위치가 바뀌어서 들어온다면...
		if(user.length >= lotto.length) {
			System.out.println("배열이 잘못되었습니다.");
			return;
		}
		int cnt = 0; //일치 개수 카운트 (보너스 제외)
		for(int i=0; i<user.length; i++) {
			if(isContains(user, lotto[i])) {
				cnt++;
			}
		}
		int bonus = lotto[lotto.length-1]; //보너스 번호 추출
		switch(cnt) {
		case 6 :
			System.out.println("1등을 축하드립니다.");
			break;
		case 5 :
			if(isContains(user, bonus)) {
				System.out.println("2등을 축하드립니다");
			}else {
				System.out.println("3등을 축하드립ㄴ디ㅏ.");
			}
			break;
		case 4 :
			System.out.println("4등을 축하드립니다.");
			break;
		case 3 :
			System.out.println("5등을 축하드립니다.");
			break;
			default :
				System.out.println("꽝!");
		}
	}
	
	
	
	public static void main(String[] args) {
		/* 로또 번호 생성
		 * user 번호 6개
		 * 1~45 까지 중 6개 번호를 랜덤 생성 (자동)
		 * 당첨 번호 7개 (보너스번호+1)
		 * 
		 * 당첨번호와 유저 번호를 비교하여 등수 추출
		 * 6개 일치 : 1등 (보너스제외)
		 * 5개 일치 + 보너스 일치 : 2등
		 * 5개 일치 : 3등
		 * 4개 일치 : 4등
		 * 3개 일치 : 5등
		 * 나머지 꽝!
		 */
//		 MethodEx03 lottoGame = new MethodEx03();
//		    
//		    int[] user = new int[6]; // 사용자 번호 배열
//		    int[] lotto = new int[7]; // 당첨 번호 배열
//
//		    // 1. 사용자 번호와 당첨 번호 생성
//		    lottoGame.numRandom(user, 6);
//		    lottoGame.numRandom(lotto, 7);
//		    
//		    // 2. 배열 출력
//		    lottoGame.printArray("사용자 번호", user);
//		    System.out.print("당첨 번호: ");
//		    for(int i = 0; i < 6; i++) {
//		        System.out.print(lotto[i] + " ");
//		    }
//		    System.out.println("(보너스 번호: " + lotto[6] + ")");
//		    
//		    // 3. 당첨 확인
//		    lottoGame.check(user, lotto);
			int[] user = new int[6]; // 사용자 번호 배열
			int[] lotto = new int[7]; // 당첨 번호 배열
			
			MethodEx03 me3 = new MethodEx03();
			me3.randomArray(user);
			me3.randomArray(lotto);
			
			//출력
			System.out.print("내 번호: ");
			me3.printArray(user);
			System.out.print("당첨번호: ");
			me3.printArray(lotto);
			
			me3.lottoRank(user, lotto);
			
			
			
			
			
			
	}

}
