
public class PracticeRegex35tep {
	public static void main(String[] args) {
		String text = "私の住所は790-8578です";
		String rx = ".*\\d{3}-\\d{4}.*";
		System.out.println(text.matches(rx));
	}
}
