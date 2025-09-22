package examStudent;

import java.util.Scanner;

public interface StudentProgram {
//		1. 학생 등록
//		2. 학생리스트 출력
//		3. 학생검색(학생정보, 수강정보)
//		4. 학생 정보수정
//		5. 학생 삭제
//		6. 수강신청(한 학생에 대한)
//		7. 수강철회(한 학생에 대한)
//		8. 과목별 신청자 리스트 (학생정보)
//		9. 종료
		void insertStudent(Scanner sc);
		void printStudent();
		void searchStudent(Scanner sc);
		void modifyStudent(Scanner sc);
		void deleteStudent(Scanner sc);
		void insertSubject(Scanner sc);
		void deleteSubject(Scanner sc);
		// 과목별 신청자 리스트(학생정보);
		void stdlist(Scanner sc);
}

