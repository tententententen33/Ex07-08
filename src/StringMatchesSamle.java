
public class StringMatchesSamle {
	public static void main(String[] args) {
		String rx = "\\d{3}-\\d{4}";
		System.out.println("790-8578".matches(rx));
		System.out.println("〒790-8578".matches(rx));
	}
}
