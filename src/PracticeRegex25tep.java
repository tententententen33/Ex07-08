import java.util.regex.Pattern;

public class PracticeRegex25tep {
	public static void main(String[] args) {
		String zip = "790-8578";
		String tel = "089-999-0000";
		
		String zipRx = "\\d{3}-\\d{4}";
		String telRx = "\\d{2,4}-\\d{2,4}-\\d{4}";
		
		System.out.println(Pattern.matches(zipRx, zip));
		System.out.println(Pattern.matches(telRx, tel));
	}
}
