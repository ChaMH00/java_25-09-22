package day17;
import java.io.FileWriter;
import java.io.IOException;

public class File04 {

	public static void main(String[] args) throws IOException {
		// C:\\FullStack\\omr\\memo\\writer.txt
		// 경로를 적지 않으면,내 프로젝트 내에 생성 
		
		String filename = "C:\\FullStack\\omr\\memo\\writer.txt";
		// 파일이름 (경로 + 파일명 + 확장자)
		FileWriter fw = new FileWriter(filename);
		for(int i=1; i<=10; i++) {
			String data = i+". test \n";
			fw.write(data);
		}
		fw.close();
	}

}
