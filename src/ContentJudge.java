
public class ContentJudge {
	public static void main(String[] args) {
		String message = "【重要】提出データはCSV形式で送信してください";
		System.out.println(message.equals("重要"));
		System.out.println(message.contains("重要"));
		System.out.println(message.startsWith("【重要】"));
		System.out.println(message.endsWith("ください"));
		System.out.println(message.indexOf("CSV"));
	}
}
