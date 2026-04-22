
public class SearchAndBranch {
	public static void main(String[] args) {
		String fileName = "report07.java";
		
		if(fileName.endsWith(".java")) {
			System.out.println("Javaのソースファイルです");
		}else {
			System.out.println("Javaファイルではありません");
		}
		
		if(fileName.indexOf("07") !=- 1) {
			System.out.println("第07回に関係するファイル名です");
		}
	}
}
