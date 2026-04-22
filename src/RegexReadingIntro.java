
public class RegexReadingIntro {
	public static void main(String[] args) {
		String rx1 = "[0-9]{3}-[0-9]{4}";
		String rx2 = "[A-Za-z]{3}";
		String rx3 = "\\d{2,4}-\\d{2,4}-\\d{4}";
		
		System.out.println(rx1);
		System.out.println(rx2);
		System.out.println(rx3);
	}
}
