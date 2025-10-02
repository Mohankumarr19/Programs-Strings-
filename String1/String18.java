package String1;
import java.util.Scanner;
public class String18 {
	public static String trimSpaces(String s)
	{
		int si=0,ei=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)!=' ')
			{
				si=i;
				break;
			}
		}
		for(int i=s.length()-1;i>0;i--)
		{
			if(s.charAt(i)!=' ')
			{
				ei=i;
				break;
			}
		}
		String t="";
		for(int i=si;i<=ei;i++)
		{
			if(s.charAt(i)!=' '  ||  s.charAt(i)==' ' && s.charAt(i+1)!=' ')
			{
				t=t+s.charAt(i);
			}	
		}
		return t;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=trimSpaces(s);
		System.out.println(res);
	}
}
//Program to trim all the spaces in the string


