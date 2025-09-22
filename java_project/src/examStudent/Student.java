package examStudent;

import java.util.ArrayList;
import java.util.List;

class Student{
	//학번(stdNum), 이름, 나이, 전화번호, 주소,
	//수강과목(Subject[5] class), cnt
	private String stdNum;
	private String stdName;
	private int stdAge;
	private String stdPhone;
	private String stdAddress;
	private List<Subject> subjectlist = new ArrayList<> ();
	
	// 생성자
	public Student() { }

	public Student(String stdNum, String stdName, int stdAge, String stdPhone, String stdAddress) {
		super();
		this.stdNum = stdNum;
		this.stdName = stdName;
		this.stdAge = stdAge;
		this.stdPhone = stdPhone;
		this.stdAddress = stdAddress;
	}

	public Student(String stdNum, String stdName) {
		super();
		this.stdNum = stdNum;
		this.stdName = stdName;
	}

	public void insertSubject(Subject sub) {
		if(subjectlist.contains(sub)) {
			System.out.println("이미 추가한 과목입니다.");
			return;
	}
	subjectlist.add(sub);
	System.out.println("수강신청 완료");
	}
	
	// 과목번호를 주면 그 과목번호를 삭제하는 메서드를 추가
	public void deleteSubject(String subNum) {
		// subject 배열에서 subNum가 몇번지에 있는지 찾기
		if(subNum == null) {
			System.out.println("과목번호가 유효하지 않습니다.");
			return;
		}
		
		boolean removed = subjectlist.removeIf(s -> getSubject().equals(subNum));
		
		if (removed) {
			System.out.println("수강철회 완료!");
		} else {
			System.out.println("찾는 과목이 없습니다.");
		}
	}
	
	// 내 정보를 출력하는 메서드
	public void printInfo() {
		System.out.println("이름: " + stdName + "(" + stdNum + ")");
		System.out.println("나이: " + stdAge + ", 전화번호: " + stdPhone);
		System.out.println("주소: " + stdAddress);
	}
	
	// 내 수강정보를 출력하는 메서드
	public void printSubject() {
		if (subjectlist.isEmpty()) { // List가 비어있는지 확인합니다.
			System.out.println("수강과목이 없습니다.");
			return;
		}
		
		System.out.println("--- 수강과목 목록 ---");
		for (Subject s : subjectlist) {
			s.printSubject();
		}
		System.out.println("-----------------");
	}
	
	public String getStdNum() {
		return stdNum;
	}

	public void setStdNum(String stdNum) {
		this.stdNum = stdNum;
	}

	public String getStdName() {
		return stdName;
	}

	public void setStdName(String stdName) {
		this.stdName = stdName;
	}

	public int getStdAge() {
		return stdAge;
	}

	public void setStdAge(int stdAge) {
		this.stdAge = stdAge;
	}

	public String getStdPhone() {
		return stdPhone;
	}

	public void setStdPhone(String stdPhone) {
		this.stdPhone = stdPhone;
	}

	public String getStdAddress() {
		return stdAddress;
	}

	public void setStdAddress(String stdAddress) {
		this.stdAddress = stdAddress;
	}

	public List<Subject> getSubject() {
		return subjectlist;
	}

	public void setSubject(List<Subject> subject) {
		this.subjectlist = subject;
	}

	@Override
	public String toString() {
		return "Student [stdNum=" + stdNum + ", stdName=" + stdName + ", stdAge=" + stdAge + ", stdPhone=" + stdPhone
				+ ", stdAddress=" + stdAddress + ", subjectlist=" + subjectlist + "]";
	}

	

		
}
