
public class Ex7_1InputStateCheck {
	public static void main(String[] args) {
		String input = " suzuki,ichiro,1998/4/12,Tokyo ";
		String cleaned = input.strip();
		
		if(cleaned.isBlank()) {
			System.out.println("入力がありません");
		}else {
			System.out.println("処理を開始できます:[" + cleaned + "]");
		}
	}
}
