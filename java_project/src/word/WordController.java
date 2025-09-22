package word;

import java.util.ArrayList;
import java.util.List;

public class WordController {

	public void addWord() {
		//기본 단어 추가
	Word w = new Word("dog");
	List<String> tmp = new ArrayList<>();
	tmp.add("강아지");
	tmp.add("개");
	tmp.add("뽀삐");
	w.setMean(tmp);;
	
	}
}
