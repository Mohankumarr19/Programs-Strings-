package String1;

import java.util.Scanner;

public class String16 {
	public static String printALLCase(String s)
	{
		String t="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>= 'a'  && ch<='z')
			{
				t=t+(char)(ch-32);
			}
			else if(ch>= 'A'  && ch<='Z')
			{
				t=t+(char)(ch+32);
			}
			else
			{
				t=t+ch;
			}
		}
		return t;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String res=printALLCase(s);
		System.out.println(res);

	}
}
//conver lowercase into uppercase first word and second word uppercase to lower case