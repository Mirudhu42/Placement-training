package time;
import java.time.format.*;
import java.time.LocalDate;

public class FormatDate {
	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		System.out.println(date.format(f));
	}
}
