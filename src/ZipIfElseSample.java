
public class ZipIfElseSample {
	public static void mian(String[] args) {
		String zip = "790-8578";
		
		boolean ok = zip.length() == 8
				&& zip.charAt(3) == '-'
				&&Character.isDigit(zip.charAt(0))
				&&Character.isDigit(zip.charAt(1))
				&&Character.isDigit(zip.charAt(2))
				&&Character.isDigit(zip.charAt(4))
				&&Character.isDigit(zip.charAt(5))
				&&Character.isDigit(zip.charAt(6))
				&&Character.isDigit(zip.charAt(7));
		
		System.out.println(ok ? "郵便番号形式です" : "形式が違います");
	}
}
