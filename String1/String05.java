package String1;
import java.util.Scanner;
public class String05 {
	public static int countSpace(String s)
	{
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==' ')
			{
				count++;
			}
		}
		return count;                         //add +1 to give the number of count words
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		
		int res=countSpace(s);
		System.out.println(res);
	}
}
//To print the number of spaces in the given string