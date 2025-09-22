package studentManager;

import java.util.Scanner;

public class StudentController implements StudentProgram {
	Student[] sa = new Student[5];
	private int count;
	
	private Subject[] subjectList= {
			new Subject(101, "java", "2025-08-20~2025-02-11", 8, "김철수", "C class"),
			new Subject(102, "DB", "2025-09-09~2025-11-11", 4, "박철수", "H class"),
			new Subject(103, "Python", "2025-01-10 ~ 2025-06-30", 5, "신청수", "D class"),
			new Subject(104, "HTML", "2025-05-20 ~ 2026-02-11", 3, "이철수", "C class"),
			new Subject(105, "C", "2025-10-10 ~ 2025-12-31", 9, "홍철수", "B class")
	};
	
	public int menuPrint(Scanner sc) {
		System.out.println("--menu--");
		System.out.println("1.학생 등록|2.학생리스트|3.학생 검색|4.수강신청|5.수강철회|6.종료");
		System.out.println("menu > ");
		return sc.nextInt();	
	}
		
	
	@Override
	public void insertStudent(Scanner sc) {
		if(count >= sa.length) {
			System.out.println("더 이상 학생을 등록할 수 없습니다.(정원초과)");
			return;
		}
		
		System.out.println("---학생 등록---");
		
		System.out.println("이름: ");
		String name = sc.next();
		
		System.out.println("나이: ");
		int age = sc.nextInt();
		
		System.out.println("전화번호: ");
		String phone  = sc.next();
		sc.nextLine();
		
		System.out.println("주소");
		String address = sc.next();
		Student st = new Student(1001+ count, name, age, phone, address);
		sa[count] = st;
		count++;
		System.out.println("학생 등록이 완료되었습니다.");
	}

	@Override
	public void printStudent() {
		System.out.println("---학생 리스트---");
		if(count == 0 || count < 0) {
			System.out.println("등록된 학생이 없습니다.");
			return;
		}
		for(int i=0; i<count; i++) {
		sa[i].printInfo();	
		}
	}

	@Override
	public void searchStudent(Scanner sc) {
		System.out.println("---학생 검색---");
		System.out.println("검색할 학생의 학번을 입력하세요.");
		int searchCode = sc.nextInt();
		
		Student foundStudent = null;
		
		for(int i=0; i<count; i++) {
			if(sa[i].getStCode() == searchCode) {
				foundStudent = sa[i];
				break;
			}
		}
		if(foundStudent != null) {
			System.out.println("---검색결과---");
			foundStudent.printInfo();
		}else {
			System.out.println("해당 학번의 학생을 찾을 수 없습니다.");
		}
		
	}

	@Override
	public void insertSubject(Scanner sc) {
		System.out.println("수강 신청");
		System.out.print("수강 신청할 학생의 학번을 입력하세요");
		int stCode = sc.nextInt();
		
		Student studentToEnroll = null;
		for(int i=0; i<count; i++) {
			if(sa[i].getStCode() == stCode) {
				studentToEnroll = sa[i];
				break;
			}
		}
		if(studentToEnroll== null) {
			System.out.println("해당 학번의 학생을 찾을 수 없습니다.");
			return;
		}
		
	    System.out.println("\n--- 수강 가능 과목 리스트 ---");
	    for (Subject subject : subjectList) {
	        System.out.println("과목코드: " + subject.getSubCode() + " | 과목명: " + subject.getSubName());
	    }
	    
	    System.out.print("수강 신청할 과목의 코드를 입력하세요: ");
	    int selectedCode = sc.nextInt();
	    
	    Subject subjectToAdd = null;
	    for (Subject subject : subjectList) {
	        if (subject.getSubCode() == selectedCode) {
	            subjectToAdd = subject;
	            break;
	        }
	    }
	    
	    if (subjectToAdd != null) {
	        // 찾은 과목을 학생에게 추가
	        studentToEnroll.addSubject(subjectToAdd);
	    } else {
	        System.out.println("잘못된 과목코드입니다. 다시 확인해주세요.");
	    }
	}	
	

	@Override
	public void deleteSubject(Scanner sc) {
		System.out.println("--수강 철회--");
		System.out.println("수강 철회할 학생의 학번을 입력해주세요.");
		int stCode = sc.nextInt();
		
		Student studentToUnenroll= null;
		for(int i=0; i< count; i++) {
			if(sa[i].getStCode()==stCode) {
				studentToUnenroll = sa[i];
				break;
			}
		}
		if(studentToUnenroll == null) {
			System.out.println("해당 학번의 학생을 찾을 수 없습니다.");
			return;
		}
		
		System.out.println("철회할 과목이름를 입력하세요:");
		sc.nextLine();
		String subCode = sc.nextLine();
		studentToUnenroll.deleteSubject(subCode);
		
	}
}

class Student{
	private int stCode;
	private String name;
	private int age;
	private String phone;
	private String adress;
	
	private Subject[] sub = new Subject[5]; //수강과목
	private int subCount = 0;
	
	public Student() {}
	public Student(int stCode, String name, int age, String phone, String adress) {
		this.stCode = stCode;
		this.name = name;
		this.age = age;
		this.phone = phone;
		this.adress = adress;
	}
	
	public void printInfo() {
		System.out.println("---학생정보---");
		System.out.println("학번: "+stCode+ "이름: "+name+"나이: "+ age
							+"전화번호: "+phone + "주소: "+ adress);
		System.out.println("---수강과목---");
		if(subCount == 0) {
			System.out.println("수강과목이 없습니다.");
		}else {
			for(int i=0; i<subCount; i++) {
				System.out.println("- "+ sub[i].getSubCode()+ " (" 
						+ sub[i].getSubName() + ")");
			}
		}
	}
	
	public void addSubject(Subject s) {
		if(subCount >= sub.length) {
			System.out.println("수강 과목은 최대 5개 까지만 신청해주세요.");
			return;
		}
		for(int i=0; i<subCount; i++) {
			if(sub[i].getSubCode()== s.getSubCode()) {
				System.out.println("이미 수강 중인 과목입니다.");
				return;
			}
		}
		sub[subCount] = s;
		subCount++;
		System.out.println(s.getSubName()+" 과목이 수강신청 되었습니다.");
	}
	
	public void deleteSubject(String subName) {
		for(int i=0; i<subCount; i++) {
			if(sub[i].getSubName().equals(subName)) {
				String deleteSubjectName= sub[i].getSubName();
				for(int j=i; j<subCount-1; j++) {
					sub[j] = sub[j+1];
				}
					sub[subCount -1] = null;
					subCount--;
					System.out.println(subName + "과목이 수강 철회되었습니다.");
					return;
			}
		}
			System.out.println("해당 과목을 찾을 수 없습니다.");
	}
	
	
	public int getStCode() {
		return stCode;
	}
	public void setStCode(int stCode) {
		this.stCode = stCode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAdress() {
		return adress;
	}
	public void setAdress(String adress) {
		this.adress = adress;
	}
	
	@Override
	public String toString() {
		return "학번=" + stCode + ", 이름" + name + ", 나이=" + age + ","
				+ " 전화번호=" + phone + ", 주소="
				+ adress + "]";
	}
	
	
	
	
	
	
}
