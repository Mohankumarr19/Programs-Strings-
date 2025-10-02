package String1;
import java.util.Scanner;
public class String12 {
	public static String rerrangeString(String s)
	{
		String t1="";
		String t2="";
		int t3=0;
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
			else if(ch>='0'  && ch<='9')
			{
				t3=t3+ch-48;  // Adding 48 is minus with ascii charcters
			}
		}
		return t1 + t2 +t3 ;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=rerrangeString(s);
		System.out.println(res);
	}
}
//Program to print first is uppercase second is lowercase and third is number (add)
