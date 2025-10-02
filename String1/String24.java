package String1;
import java.util.Scanner;
public class String24 {
	public static void printAllSubString(String s, int k)
	{
		String t="";
		for(int i=0;i<=s.length()-k;i++)
		{
			t="";
			for(int j=i;j<i+k;j++)
			{
				t=t+s.charAt(j);
			}
			System.out.println(t);
		}
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		int k=scanner.nextInt();
		
		printAllSubString(s,k);	
	}
}
//Program to print all the substrings in a given string
//mississiippi
//miss
//issi
//sssi
//....