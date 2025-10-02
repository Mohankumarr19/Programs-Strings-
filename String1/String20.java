package String1;
import java.util.Scanner;
public class String20 {
	public static String modifyString(String s)
	{
		String t="";
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='a')
			{
				t=t+"*";
			}
			else
			{
				t=t+s.charAt(i);
			}
		}
		return t;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=modifyString(s);
		System.out.println(res);

	}
}
//Program to print  'a' is replace by *  in the string


	
