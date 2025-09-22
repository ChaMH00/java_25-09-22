package studentManager;

import java.util.Scanner;

public interface StudentProgram {
//	1. 학생 등록
//	2. 학생리스트 출력
//	3. 학생검색(학생정보, 수강정보)
//	4. 수강신청(한 학생에 대한)
//	5. 수강철회(한 학생에 대한)
//	6. 종료
	
	void insertStudent(Scanner sc);
	void printStudent();
	void searchStudent(Scanner sc); // 매개변수 int studentNum 가능
	void insertSubject(Scanner sc); // 매개변수 int subjectNum 가능
	void deleteSubject(Scanner sc); // 매개변수 int subjectNum 가능
}
