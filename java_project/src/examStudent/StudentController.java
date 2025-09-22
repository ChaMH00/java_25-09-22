package examStudent;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentController implements StudentProgram{
	private List<Student> std = new ArrayList<>();
	private List<Subject> sub = new ArrayList<> ();

	public void addStudent() {
		std.add(new Student("1", "이순신", 20, "010-1111-2222", "서울시"));
		std.add(new Student("2", "박철수", 23, "010-2222-2222", "부산시"));
		std.add(new Student("3", "김영이", 25, "010-3333-2222", "수원시"));
	}
	
	public void addSubject() {
		sub.add(new Subject("111", "C", "250315~250415", 3, "홍길동", "A강의실"));
		sub.add(new Subject("222", "C++", "250415~250415", 4,"박길동", "B강의실"));
		sub.add(new Subject("333", "JAVA", "250515~250415", 5,"최길동", "C강의실"));
		sub.add(new Subject("444", "Python", "250615~250415", 6,"김길동", "D강의실"));
		sub.add(new Subject("555", "HTML", "250715~250415", 7,"한길동", "E강의실"));
	}
	
	public void printSubList() {
		int i=0;
		for(Student s : std) {
			System.out.println(i + ". ");
			i++;
			s.printSubject();
		}
	}
	
	public int menuPrint(Scanner scan) {
		System.out.println("--menu--");
		System.out.println("1.학생 등록|2.학생리스트|3.학생검색");
		System.out.println("4.학생정보수정|5.학생삭제|6.수강신청");
		System.out.println("7.수강철회|8.과목별 신청자리스트|9.종료");
		System.out.println("menu > ");
		return scan.nextInt();
	}
	
	// 학생을 이름으로 찾는 도우미 메서드 (StudentController 클래스 안에 추가)
	private Student findStudentByName(String name) {
	    for (Student s : std) {
	        if (s.getStdName().equals(name)) {
	            return s;
	        }
	    }
	    return null;
	}

	// 과목을 번호로 찾는 도우미 메서드 (StudentController 클래스 안에 추가)
	private Subject findSubjectByNum(String num) {
	    for (Subject s : sub) {
	        if (s.getSubNum().equals(num)) {
	            return s;
	        }
	    }
	    return null;
	}
	
	
		
	
	@Override

	public void insertStudent(Scanner sc) {

	// printSubList();
	// 학생등록
	System.out.println("학번>");
	String num = sc.next();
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


	}

	@Override
    public void printStudent() {
        System.out.println("--전체 학생명단--");
        
        // for-each 문을 사용해 List의 요소를 순회하고 출력
        for (Student s : std) {
            s.printInfo(); // Student 클래스의 printInfo() 메서드 사용
            System.out.println("---");
        }
        
        if (std.isEmpty()) {
            System.out.println("등록된 학생이 없습니다.");
        }
    }

	@Override
    public void searchStudent(Scanner sc) {
        System.out.println("검색할 학생 이름:");
        String name = sc.next();
        
        Student foundStudent = null;
        for (Student s : std) {
            if (s.getStdName().equals(name)) {
                foundStudent = s;
                break;
            }
        }
        
        if (foundStudent != null) {
            System.out.println("--검색결과--");
            foundStudent.printInfo();
            foundStudent.printSubject(); // 학생의 수강과목도 출력
        } else {
            System.out.println("검색 결과가 없습니다.");
        }
    }

	@Override
    public void modifyStudent(Scanner sc) {
        System.out.println("수정할 학생 이름:");
        String name = sc.next();
        
        Student studentToModify = null;
        for (Student s : std) {
            if (s.getStdName().equals(name)) {
                studentToModify = s;
                break;
            }
        }
        
        if (studentToModify == null) {
            System.out.println("수정할 학생을 찾을 수 없습니다.");
            return;
        }

        // 학생 정보 수정 로직
        System.out.println("새로운 나이를 입력하세요:");
        studentToModify.setStdAge(sc.nextInt());
        System.out.println("새로운 전화번호를 입력하세요:");
        studentToModify.setStdPhone(sc.next());
        System.out.println("새로운 주소를 입력하세요:");
        sc.nextLine(); // nextInt() 후 남은 줄바꿈 문자 제거
        studentToModify.setStdAddress(sc.nextLine());

        System.out.println("수정 완료!");
        studentToModify.printInfo();
    }
	
	@Override
	public void deleteStudent(Scanner sc) {
		System.out.println("삭제할 학생이름:");
		String name = sc.next();
		Student studentToRemove = null;
		
		for (Student s : std) {
			if (s.getStdName().equals(name)) {
				studentToRemove = s;
				break; 
			}
		}
		
		if (studentToRemove != null) {
			std.remove(studentToRemove);
			System.out.println("학생 " + name + "이(가) 삭제되었습니다.");
		} else {
			System.out.println("삭제할 학생 " + name + "을(를) 찾을 수 없습니다.");
		}		
	}

	@Override
	public void insertSubject(Scanner sc) {
	    System.out.println("--수강신청--");
	    
	    // 1. 전체 과목 목록 출력 (사용자가 과목 번호를 보고 선택할 수 있도록)
	    System.out.println("신청 가능한 과목 목록:");
	    for (Subject s : sub) {
	        s.printSubject();
	    }
	    
	    // 2. 사용자로부터 과목 번호 입력받기
	    System.out.println("신청할 과목 번호를 입력하세요:");
	    String subNum = sc.next();
	    
	    // 3. (추가) 학생 명단에서 수강 신청할 학생을 선택하는 로직
	    // 예: "수강신청할 학생의 이름을 입력하세요." 와 같은 로직
	    System.out.println("수강신청할 학생의 이름을 입력하세요:");
	    String stdName = sc.next();
	    
	    Student student = findStudentByName(stdName);
	    if (student == null) {
	        System.out.println("해당 학생을 찾을 수 없습니다.");
	        return;
	    }
	    
	    // 4. 입력받은 과목 번호로 Subject 객체를 찾기
	    Subject subjectToAdd = findSubjectByNum(subNum);
	    if (subjectToAdd == null) {
	        System.out.println("해당 과목을 찾을 수 없습니다.");
	        return;
	    }
	    
	    // 5. 학생의 subjectList에 과목 추가
	    student.insertSubject(subjectToAdd);
	}

	

	@Override
	public void deleteSubject(Scanner sc) {
	    System.out.println("--수강철회--");

	    // 1. 수강철회할 학생 선택
	    System.out.println("수강철회할 학생의 이름을 입력하세요:");
	    String stdName = sc.next();
	    
	    Student student = findStudentByName(stdName);
	    if (student == null) {
	        System.out.println("해당 학생을 찾을 수 없습니다.");
	        return;
	    }
	    
	    // 2. 학생이 수강 중인 과목 목록 출력
	    System.out.println("현재 수강 중인 과목:");
	    student.printSubject();

	    // 3. 삭제할 과목 번호 입력받기
	    System.out.println("철회할 과목 번호를 입력하세요:");
	    String subNum = sc.next();

	    // 4. 학생의 과목 리스트에서 해당 과목 삭제
	    student.deleteSubject(subNum);
	}
	
	// 과목별로 학생 목록을 출력하는 메서드
	public void stdlist(Scanner sc) {
	    System.out.println("--- 과목별 수강 학생 목록 ---");

	    // 1. 전체 과목 리스트(sub)를 순회합니다.
	    for (Subject subject : sub) {
	        System.out.println("과목: " + subject.getSubName() + " (" + subject.getSubNum() + ")");

	        // 이 과목을 수강하는 학생들을 담을 임시 리스트
	        List<Student> studentsInSubject = new ArrayList<>();

	        // 2. 전체 학생 리스트(std)를 순회하며 해당 과목을 수강하는 학생을 찾습니다.
	        for (Student student : std) {
	            // 학생이 해당 과목을 수강하고 있는지 확인합니다.
	            // Student 클래스의 getSubjectList().contains() 메서드를 사용합니다.
	            if (student.getSubject().contains(subject)) {
	                studentsInSubject.add(student);
	            }
	        }
	        
	        // 3. 찾은 학생들을 출력합니다.
	        if (studentsInSubject.isEmpty()) {
	            System.out.println("  > 이 과목을 수강하는 학생이 없습니다.");
	        } else {
	            for (Student s : studentsInSubject) {
	                System.out.println("  - " + s.getStdName() + " (" + s.getStdNum() + ")");
	            }
	        }
	        System.out.println("---------------------------------");
	    }
	}

	
}