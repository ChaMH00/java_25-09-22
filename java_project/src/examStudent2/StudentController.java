package examStudent2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class StudentController {
	private List<Student> studentList = new ArrayList<>();
	private List<Subject> subList = new ArrayList<>();
	
	public void addStudent() {
		studentList.add(new Student("1", "이순신", 20, "010-1111-2222", "서울시"));
		studentList.add(new Student("2", "박철수", 23, "010-2222-2222", "부산시"));
		studentList.add(new Student("3", "김영이", 25, "010-3333-2222", "수원시"));
	}
	
	public void addSubject() {
		subList.add(new Subject("111", "C", "250315~250415", 3, "홍길동", "A강의실"));
		subList.add(new Subject("222", "C++", "250415~250415", 4,"박길동", "B강의실"));
		subList.add(new Subject("333", "JAVA", "250515~250415", 5,"최길동", "C강의실"));
		subList.add(new Subject("444", "Python", "250615~250415", 6,"김길동", "D강의실"));
		subList.add(new Subject("555", "HTML", "250715~250415", 7,"한길동", "E강의실"));
	}
	
	public int menuPrint(Scanner sc) {
		System.out.println("--menu--");
		System.out.println("1.학생 등록|2.학생리스트|3.학생검색");
		System.out.println("4.학생정보수정|5.학생삭제|6.수강신청");
		System.out.println("7.수강철회|8.과목별 신청자리스트|9.종료");
		System.out.println("menu > ");
		return sc.nextInt();
	}
	
	public void insertStudent(Scanner sc) {
		// 학생등록
			System.out.println("학번>");
			String num = sc.next();
			// 학번 중복 불가처리
			if(studentList.contains(new Student(num))) {
				System.out.println("이미 있는 학번입니다.");
				return;
			}
			// 만약 equals 오버라이딩 부분이 없다면...
//			for(Student s : studentList) {
//				if(s.getStdNum().equals(num)) {
//					System.out.println("이미 있는 학번입니다.");
//					return;
//				}
//			}
			
			System.out.println("이름>");
			String name = sc.next();
			System.out.println("나이>");
			int age = sc.nextInt();
			System.out.println("전화번호>");
			String phone = sc.next();
			System.out.println("주소>");
			sc.nextLine(); // 위쪽 공백 처리
			String address = sc.nextLine();
			
			// 학생 객체 명단
			Student s = new Student(num, name, age, phone, address);
			studentList.add(s);
			System.out.println("학생등록완료");
	}
	
	public void printSudent() {
		// 학생목록
		System.out.println("---학생목록---");
		for(Student s: studentList) {
			s.printInfo();
			s.printSubject();
		}
		System.out.println("----------------");
	}
	
	public void searchStudent(Scanner sc) {
		System.out.println("학번>");
		String num = sc.next();
		// indexOf(object) : 해당 객체가 몇번지에 있느닞 확인
		int index = studentList.indexOf(new Student(num));
		if(index == -1) {
			System.out.println("검색 학생이 없습니다.");
			return;
		}
		System.out.println("--검색 결과--");
		studentList.get(index).printInfo();
		studentList.get(index).printSubject();
	}
	
	public void insertSubject(Scanner sc) {
		// 수강신청
		System.out.println("학번>");
		String num = sc.next();
		int index = studentList.indexOf(new Student(num));
		if(index == -1) {
			System.out.println("신청 학생이 없습니다.");
			return;
		}
		System.out.println("--수강신청 목록--");
		int cnt =0;
		for(Subject s : subList) {
			System.out.println(cnt+".");
			s.printSubject();
			cnt++;
		}
		System.out.println("--------------------");
		System.out.println("수강신청 번호>");
		String subNum = sc.next();
		int subNumInt = Integer.parseInt(subNum);
		if(subNumInt > subList.size() || subNumInt <= 0) {
			System.out.println("과목코드를 확인해주세요:");
			return;
		}
		// 내가 선택한 과목
		Subject mysub = subList.get(Integer.parseInt(subNum)-1);
		studentList.get(index).insertSubject(mysub);
	}
	
	public void deleteSubject(Scanner sc) {
		// 수강삭제
		System.out.println("학번>");
		String num = sc.next();
		int index = studentList.indexOf(new Student(num));
		if(index == -1) {
			System.out.println("신청 학생이 없습니다.");
			return;
		}
		System.out.println("--학제 과목번호 선택--");
		studentList.get(index).printSubject();
		String subNum = sc.next();
		studentList.get(index).deleteSubject(subNum);
	}
	
	public void modifyStudent(Scanner sc) {
		// 학생정보수정
		// 학번을 입력받아 해당 학번을 삭제하고, 다시 등록
		System.out.println("학번>");
		String num = sc.next();
//		studentList.remove(new Student(num));
		if (!studentList.remove(new Student(num))) { 
	        System.out.println("해당 학번의 학생이 없습니다.");
	        return;
	    }
		insertStudent(sc);
	}
	
	public void deleteStudent(Scanner sc) {
		// 학생삭제
		System.out.println("학번>");
		String num = sc.next();
		if (!studentList.remove(new Student(num))) { 
	        System.out.println("해당 학번의 학생이 없습니다.");
	        return;
	    }
		System.out.println("학생삭제완료!");
	}
	
	public void stdlist(Scanner sc) {
		// 과목별 학생 리스트
		System.out.println("학번>");
		String subNum = sc.next();
		int index = subList.indexOf(new Subject(subNum));
		String name = subList.get(index).getSubName();
		System.out.println("--"+name+" 수강자 명단--");
		int cnt = 0;
		for(Student s : studentList) {
			if(s.getSubject().contains(new Subject(subNum))) {
				s.printInfo();
				cnt++;
			}
		}
		if(cnt == 0) {
		System.out.println("수강자가 없습니다.");
		
	}
	}
}
