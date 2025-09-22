package day16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StreamEx01 {

	public static void main(String[] args) {
		// class 생성 Student (이름, 점수)
		
		// Student class List 생성  객체를 추가
		
		// 학생 출력 => 홍길동 : 56
		
		// 점수합계 출력
		
		// 전체 인원수
		
		// 점수가 80점 이상인 학생의 인원수
		
		// 정렬 : 이름순으로 가나다라 정렬 (이름순으로 오름차순)
		
		// 정렬 : 점수가 높은 순으로 정렬 (점수기준 내림차순)
		List<Student> student = new ArrayList<>();
		student.add(new Student("홍길동", 100));
		student.add(new Student("차문호", 100));
		student.add(new Student("유재석", 70));
		student.add(new Student("강호동", 100));
		student.add(new Student("이수근", 50));
		student.add(new Student("은지원", 30));
		student.add(new Student("김민지", 45));
		student.add(new Student("이영호", 55));
		
		System.out.println("---학생 출력---");
		//toString 사용
		student.stream().forEach(n -> System.out.println(n));
		System.out.println("--------------");
		//toString 없이 출력
		student.stream().forEach(n -> {
			String name = n.getName();
			int score = n.getScore();
			System.out.println(name+":"+score);
		});
		System.out.println("---------------");
		System.out.println("---점수합계---");
		int sum = student.stream()
                .mapToInt(n -> n.getScore())
                .sum();
		System.out.println("점수 합계: " + sum);
		System.out.println("---전체 인원수---");
		Long totalStudents = student.stream().count();
        System.out.println("전체 인원수: " + totalStudents);
        
        System.out.println("---점수가 80점 이상인 학생의 인원수");
        long highAchievers = student.stream()
                .filter(s -> s.score >= 80)
                .count();
        System.out.println("80점 이상인 학생 수: " + highAchievers);
        
        System.out.println("---이름기준 오름차순---");
        student.stream()
        .sorted(new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
        	return o2.getName().compareTo(o1.getName());
        	}
        })
        .forEach(n -> System.out.printf("%s : %d\n", n.getName(),n.getScore()));
        System.out.println("---점수기준 내림차순---");
        Comparator<Student> byScore =
        		Comparator.comparing(Student::getScore).reversed().thenComparing(Student::getName);
        student.sort(byScore);
        System.out.println(student);
        
        student.stream().sorted(byScore).forEach(n -> System.out.println(n));
        
        // 클래스 구현용 : Comparable
        // 익명클래스 용 : Comparator
        System.out.println("--Comparable 구현--");
        student.stream().sorted().forEach(System.out::println);
        
	}

}

class Student{
	String name;
	int score;
	
	public Student() {}
	
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return name+" : " + score;
	}
	
	public int compareTo(Student o) {
		// this : o 비교
		return o.getScore() - this.score;
	}
	
}
