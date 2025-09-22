package studentManager;

import java.util.Scanner;

public class StudentMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		StudentController scl = new StudentController();
//		1. 학생 등록
//		2. 학생리스트 출력
//		3. 학생검색(학생정보, 수강정보)
//		4. 수강신청(한 학생에 대한)
//		5. 수강철회(한 학생에 대한)
//		6. 종료
		int menu = 0;
		do {
			// 컨트롤러에 메서드 추가하기
			// 리턴 int 매개변수(Scan)
			menu = scl.menuPrint(sc);
			
			switch(menu) {
			case 1: scl.insertStudent(sc); break;
			case 2: scl.printStudent(); break;
			case 3: scl.searchStudent(sc); break;
			case 4: scl.insertSubject(sc); break;
			case 5: scl.deleteSubject(sc); break;
			case 6: System.out.println("종료합니다."); break;
			default: System.out.println("잘못된 메뉴 입니다.");
			}
			
		}while(menu != 6);
		
		sc.close();

	}

}
