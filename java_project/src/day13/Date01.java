package day13;

import java.util.Calendar;
import java.util.Date;

public class Date01 {

	public static void main(String[] args) {
		// 날짜 시간 클래스
		/* Date 클래스 => Deprecated(비권장) 
		 *  / Calendar / LocalDateTime 
		 * */
		Date date = new Date();
		System.out.println(date);
		System.out.println(date.getDate());
		
		Calendar c = Calendar.getInstance();
		System.out.println(c.get(Calendar.YEAR));
		int year = c.get(Calendar.YEAR);
		// 월 0~11로 표현 => +1을 붙여줘야됨
		System.out.println(c.get(Calendar.MONTH)+1);
		int month = c.get(Calendar.MONTH)+1;
		System.out.println(c.get(Calendar.DAY_OF_MONTH));
		int day = c.get(Calendar.DAY_OF_MONTH);
		// 일 ~ 토인데 일요일이 1부터 시작 일(1), 월(2), 화(3), 수(4), 목(5), 금(6)
		System.out.println(c.get(Calendar.DAY_OF_WEEK));
		int d = c.get(Calendar.DAY_OF_WEEK);
		String korean ="";
		if(d == 1) {
			korean = "일";
		}else if(d == 2) {
			korean = "월";
		}else if(d == 3) {
			korean = "화";
		}else if(d == 4) {
			korean = "수";
		}else if(d == 5) {
			korean = "목";
		}else if(d == 6) {
			korean = "금";
		}else if(d == 7) {
			korean = "토";
		}
		
		System.out.println(c.get(Calendar.DAY_OF_YEAR));
		
		//2025.09.11 (목)
		System.out.println(year+"."+month+"."+day+"("+korean+")");
		
		int hour = c.get(Calendar.HOUR);
		int minute = c.get(Calendar.MINUTE);
		int second = c.get(Calendar.SECOND);
		
		// ampm => 0(am) 1(pm)
		int ampm = c.get(Calendar.AM_PM);
		
		// 오후 2:48:13
		String am = "";
		String[] ampmString = {"오전", "오후"};
		
		if(ampm == 0) {
			System.out.print("오전");
		}else if(ampm == 1) {
			System.out.print("오후");
		}
		System.out.println(am + " "+ hour+":"+minute+":"+second);
//		System.out.println((ampm==1? "오후" : "오전")+ hour+":"+minute+":"+second);
//		System.out.println(ampmString[ampm] + " " +hour+":"+minute+":"+second);
		 
		
		
	}

}
