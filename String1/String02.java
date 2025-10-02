package String1;
import java.util.Scanner;
public class String02 {
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		String s=scan.nextLine();
		for(int i=0;i<s.length();i++)
		{
			System.out.println(s.charAt(i));
		}
	}
}
//To print the given string   scan.next()--->print word  ||     scan.nextLine()--->  print line collection word