package studentManager;

public class Subject {
	private int subCode; //과목코드
	private String subName; //과목이름
	private String period; // 수강기간
	private int dayTime; //하루 수업시간
	private String tName; //강사명
	private String cRoom; //강의실
	
	public Subject() {}
	public Subject(String subName, int subCode) {
		this.subName = subName;
		this.subCode = subCode;
	}
	public Subject(int subCode, String subName, String period, int dayTime,
					String tName, String cRoom) {
		this.subCode = subCode;
		this.subName = subName;
		this.period = period;
		this.dayTime = dayTime;
		this.tName = tName;
		this.cRoom = cRoom;		
		}
	
	public void printInfo() {
		System.out.println("---과목정보---");
		System.out.println("과목코드: " + subCode + " 과목이름: "+ subName
							+ " 수강기간: "+ period + " 시수: " + dayTime
							+ " 강사명: " + tName + " 강이실 : "+ cRoom);	
	}
	public int getSubCode() {
		return subCode;
	}
	public void setSubCode(int subCode) {
		this.subCode = subCode;
	}
	public String getSubName() {
		return subName;
	}
	public void setSubName(String subName) {
		this.subName = subName;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public int getDayTime() {
		return dayTime;
	}
	public void setDayTime(int dayTime) {
		this.dayTime = dayTime;
	}
	public String gettName() {
		return tName;
	}
	public void settName(String tName) {
		this.tName = tName;
	}
	public String getcRoom() {
		return cRoom;
	}
	public void setcRoom(String cRoom) {
		this.cRoom = cRoom;
	}
	@Override
	public String toString() {
		return "[과목코드=" + subCode + ", 과목이름=" + subName + ","
				+ " 수강기간=" + period + ", 시수=" + dayTime
				+ ", 강사명=" + tName + ", 강의실=" + cRoom + "]";
	}
	
	
}
