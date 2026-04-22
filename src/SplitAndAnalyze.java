
public class SplitAndAnalyze {
	public static void main(String[] args) {
		String data = " suzuki , ichiro , 1998/4/12 , Tokyo ";
		String[] parts = data.split(",");
		
		for (int i = 0; i < parts.length; i++) {
			parts[i] = parts[i].trim();
		}
		
		if(parts.length == 4) {
			String familyName = parts[0];
			String firstName = parts[1];
			String birth = parts[2];
			String city = parts[3];
			
			int slashPos = birth.indexOf("/");
			String year = birth.substring(0, slashPos);
			
			System.out.println("性: " + familyName);
			System.out.println("名: " + firstName);
			System.out.println("出生年: " + year);
			System.out.println("移住地: " + city);
			
		}else {
			System.out.println("データの項目数が想定と違います");
		}
	}
}
