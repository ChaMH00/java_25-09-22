package examStudent2;

import java.util.Scanner;

import examStudent.StudentController;

public class StudentMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		StudentController scl = new StudentController();
//		1. 학생 등록
//		2. 학생리스트 출력
//		3. 학생검색(학생정보, 수강정보)
//		4. 학생 정보수정
//		5. 학생 삭제
//		6. 수강신청(한 학생에 대한)
//		7. 수강철회(한 학생에 대한)
//		8. 과목별 신청자 리스트 (학생정보)
//		9. 종료
		scl.addSubject(); 
		scl.addStudent();
		
		int menu = 0;
		do {
			menu = scl.menuPrint(sc);
			
			switch(menu) {
			case 1: scl.insertStudent(sc); break;
			case 2: scl.printStudent(); break;
			case 3: scl.searchStudent(sc); break;
			case 4: scl.modifyStudent(sc); break;
			case 5: scl.deleteStudent(sc); break;
			case 6: scl.insertSubject(sc); break;
			case 7: scl.deleteSubject(sc); break;
			case 8: scl.stdlist(sc); break;
			case 9: System.out.println("종료"); break;
			default: System.out.println("잘못된 메뉴입니다.");
			}
		}while(menu != 9);
		
		sc.close();
		
	}
}