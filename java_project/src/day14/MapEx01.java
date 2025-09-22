package day14;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MapEx01 {

	public static void main(String[] args) {
		// map을 활용한 단어장 프로그램 작성
		/* 1.단어등록|2.단어검색|3.단어수정|4.단어출력|5.단어삭제|6.종료
		 * WordController 생성하여 Map을 멤버변수로 선언하여
		 * 메서드로 구현
		 * 기본단어 5가지 미리등록되어있고 등록하면 6번쨰에 입력되도록
		 * 
		 * 기본적인 CRUD
		 * C : create(생성) => 등록, 추가
		 * R : read(읽기) => 조회, 전체 출력 (기출변형이 많음)
		 * U : Update(수정)
		 * D : Delete(삭제)
		 * 
		 * */		
		Scanner sc = new Scanner(System.in);
		WordController wc = new WordController();
		int menu = 0;
		
		do {
			System.out.println("-------메뉴-------");
			System.out.println("1.단어등록|2.단어검색|3.단어수정|4.단어출력|5.단어삭제|6.단어를 파일로 출력|7.종료");
			System.out.println("메뉴를 선택하세요.");
			try {
			menu = sc.nextInt();
			} catch (Exception e) {
				System.out.println("잘못된 메뉴입니다.다시 선택하세요.");
				sc.nextLine();
				continue;
			}
			sc.nextLine();
			
			switch(menu) {
				case 1 :
					System.out.println("단어를 입력하세요:");
                    String wordToAdd = sc.nextLine();
                    wc.addWord(wordToAdd, sc);
                    break;
				case 2 :
					System.out.println("검색할 단어를 입력하세요:");
                    String wordToSearch = sc.nextLine();
                    wc.searchWord(wordToSearch);
                    break;
				case 3 :
					 System.out.println("수정할 단어를 입력하세요:");
	                 String wordToModify = sc.nextLine();
	                 wc.modifyWord(wordToModify, sc);
	                 break;
				case 4 :
					wc.printWords();
					break;
				case 5 :
					System.out.println("삭제할 단어를 입력하세요:");
                    String wordToDelete = sc.nextLine();
                    wc.deleteWord(wordToDelete);
                    break;
				case 6:
                    wc.saveToFile();
                    break;
                case 7:
                    System.out.println("프로그램을 종료합니다.");
                    break;
                default :
                	System.out.println("유효하지 않은 메뉴입니다.");
			}
		}while(menu!=7);
		
		sc.close();
		
		
	}

}

class WordController {
    Map<String, List<String>> wordMap = new HashMap<>();

    // Constructor to add initial words
    public WordController() {
        wordMap.put("apple", new ArrayList<>(Arrays.asList("사과", "apple tree", "사과나무")));
        wordMap.put("banana", new ArrayList<>(Arrays.asList("바나나")));
        wordMap.put("orange", new ArrayList<>(Arrays.asList("오렌지", "귤")));
        wordMap.put("peach", new ArrayList<>(Arrays.asList("복숭아")));
        wordMap.put("kiwi", new ArrayList<>(Arrays.asList("키위", "키위새")));
    }

    // 1. 단어 등록
    public void addWord(String word, Scanner sc) {
        if (wordMap.containsKey(word)) {
            System.out.println("이미 존재하는 단어입니다. 뜻을 추가하시겠습니까? (y/n)");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("y")) {
                System.out.println("새로운 뜻을 입력하세요:");
                String newMeaning = sc.nextLine();
                wordMap.get(word).add(newMeaning);
                System.out.println("새로운 뜻이 성공적으로 추가되었습니다.");
            }
        } else {
            List<String> meanings = new ArrayList<>();
            System.out.println("뜻을 입력하세요 (입력 완료: 'n' 입력):");
            String input;
            while (true) {
                input = sc.nextLine();
                if (input.equalsIgnoreCase("n")) {
                    break;
                }
                meanings.add(input);
            }
            wordMap.put(word, meanings);
            System.out.println("단어 '" + word + "'가 성공적으로 등록되었습니다.");
        }
    }

    // 2. 단어 검색
    public void searchWord(String word) {
        if (wordMap.containsKey(word)) {
            System.out.println("단어 '" + word + "'의 뜻:");
            wordMap.get(word).forEach(meaning -> System.out.println("- " + meaning));
        } else {
            System.out.println("단어 '" + word + "'에 대한 검색 결과가 없습니다.");
        }
    }

    // 3. 단어 수정
    public void modifyWord(String word, Scanner sc) {
        if (wordMap.containsKey(word)) {
            System.out.println("현재 뜻: " + wordMap.get(word));
            System.out.println("새로운 뜻을 입력하세요 (기존 뜻을 덮어씁니다. 입력 완료: 'n' 입력):");
            List<String> newMeanings = new ArrayList<>();
            String input;
            while (true) {
                input = sc.nextLine();
                if (input.equalsIgnoreCase("n")) {
                    break;
                }
                newMeanings.add(input);
            }
            wordMap.put(word, newMeanings);
            System.out.println("단어 '" + word + "'의 뜻이 성공적으로 수정되었습니다.");
        } else {
            System.out.println("수정할 단어가 존재하지 않습니다.");
        }
    }

    // 4. 단어 출력
    public void printWords() {
        System.out.println("--- 전체 단어 목록 ---");
        wordMap.forEach((word, meanings) -> System.out.println(word + " : " + meanings));
    }

    // 5. 단어 삭제
    public void deleteWord(String word) {
        if (wordMap.containsKey(word)) {
            wordMap.remove(word);
            System.out.println("단어 '" + word + "'가 성공적으로 삭제되었습니다.");
        } else {
            System.out.println("삭제할 단어가 존재하지 않습니다.");
        }
    }

    // 6. 단어를 파일로 출력
    public void saveToFile() {
        try (FileWriter fw = new FileWriter("word.txt")) {
            for (Map.Entry<String, List<String>> entry : wordMap.entrySet()) {
                fw.write(entry.getKey() + ": " + String.join(", ", entry.getValue()) + "\n");
            }
            System.out.println("단어가 word.txt 파일에 성공적으로 저장되었습니다.");
        } catch (IOException e) {
            System.out.println("파일 저장 중 오류가 발생했습니다: " + e.getMessage());
        }
    }
}