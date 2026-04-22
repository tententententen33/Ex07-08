
public class BirthYearExtract {
	public static void main(String[] args) {
		String birth = "1998/4/12";
		
		int slashPos = birth.indexOf("/");
		
		if(slashPos != -1) {
			String year = birth.substring(0, slashPos);
			System.out.println("出生年: " + year);
		}else {
			System.out.println("日付の形式が正しくありません");
		}
	}
}
