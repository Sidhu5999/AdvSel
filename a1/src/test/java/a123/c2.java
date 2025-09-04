package a123;
import java.util.Set;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

public class c2 {	
	public static void main(String[] args) {
		Set<String> set = Set.of("A", "B", "C", "D", "E");
		String value = set.toArray(new String[1])[1];
		System.out.println(value);
	}
	
}
