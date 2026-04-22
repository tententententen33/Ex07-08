
public class MatchRangeControl {
	public static void main(String[] args) {
		String target = "私の住所は790-8578です";
		
		String full = "\\d{3}-\\d{4}";
		String prefix = "\\d{3}-\\d{4}.*";
		String suffix = ".*\\d{3}-\\d{4}";
		String partial = ".*\\d{3}-\\d{4}.*";
		
		System.out.println(target.matches(full));
		System.out.println(target.matches(prefix));
		System.out.println(target.matches(suffix));
		System.out.println(target.matches(partial));
	}
}
