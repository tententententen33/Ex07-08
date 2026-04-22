
public class PracticeRegex1 {
	public static void main(String[] args) {
		String rx = "\\d{3}-\\d{4}";
		String[] data = {"790-8578", "79-8578", "abc-defg"};
		
		for (String s : data) {
			System.out.println(s + " -> " + s.matches(rx));
		}
	}
}
