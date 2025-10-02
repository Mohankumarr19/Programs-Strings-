package String1;
import java.util.Scanner;
public class String27 {
	public static void printAllSubString(String s)
	{
		String t="";
		for(int size=1;size<=s.length();size++)
		{
			for(int i=0;i<=s.length()-size;i++)
			{
				t="";
				for(int j=i;j<i+size;j++)
				{
					t=t+s.charAt(j);
				}
				System.out.println(t);
			}
		}
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();

		printAllSubString(s);	
	}
}
// Write a program to print all the substring