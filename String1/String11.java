package String1;
import java.util.Scanner;
public class String11 {
	public static String rerrangeString(String s)
	{
		String t1="";
		String t2="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A'  && ch<='Z')
			{
				t1=t1 + ch;
			}
			else if(ch>='a'  && ch<='z')
			{
				t2=t2+ ch;
			}
			
		}
		return t1 + t2 ;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=rerrangeString(s);
		System.out.println(res);

	}
}
//Program to print first is uppercase second is lowercase
