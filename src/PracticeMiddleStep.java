
public class PracticeMiddleStep {
	public static void main(String[] args) {
		String input = " suzuki , ichiro , 1998/4/12 , Tokyo";
		String cleaned = input.strip();
		
		if(cleaned.isBlank()) {
			System.out.println("入力がありません");
			return;
		}
		
		String[] parts = cleaned.split(",");
			
		if(parts.length != 4) {
			System.out.println("データ形式が正しくありません");
			return;
		}
			
		for (int i = 0; i < parts.length; i++) {
			parts[i] = parts[i].trim();
		}
		
		String birth = parts[2];
		int slashPos = birth.indexOf("/");
		String year = birth.substring(0, slashPos);
		
		String message = String.format(
				"氏名:%s %s/n 出生年:%s年\n居住地:%s",
				parts[0], parts[1], year, parts[3]);
		System.out.println(message);
	}
}
