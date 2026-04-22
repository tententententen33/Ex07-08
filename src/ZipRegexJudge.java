import java.util.regex.Pattern;

public class ZipRegexJudge {
	public static void main(String[] args) {
		String zip = "790-8578";
		String rx = "\\d{3}-\\d{4}";
		
		boolean ok = Pattern.matches(rx, zip);
		System.out.println(ok ? "郵便番号形式です" : "形式が違います");
	}
}
