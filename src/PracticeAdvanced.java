
public class PracticeAdvanced {
	public static void main(String[] args) {
		String record = "emp-1024:Tanaka taro|Sales|2021-04-01";
		
		if(!record.contains(":")||!record.contains("|")) {
			System.out.println("レコード形式が正しくありません");
			return;
		}
		//splitを使って1つの文字列を":"で2つに分ける
		String[] firstSplit = record.split(":",2);
		String empId = firstSplit[0];
		String body = firstSplit[1];
		
		String[] details = body.split("\\|");
		if(details.length != 3) {
			System.out.println("詳細データの数が正しくありません");
			return;
		}
		
		String fullName = details[0].trim();
		String department = details[1].trim();
		String joined = details[2].trim();
		
		String[] dateParts = joined.split("-");
		String joinedView = String.format("%s年%s月%s日",dateParts[0], dateParts[1], dateParts[2]);
		
		String result = String.format(
				"社員ID:%s\n氏名:%s\n所属:%s\n入社日:%s",
				empId, fullName, department, joinedView);
		System.out.println(result);
	}
}
