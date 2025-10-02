package String1;
import java.util.Scanner;
public class String29 {
	public static int countWords(String s)
	{
		int count=0;
		for(int i=0;i<s.length()-1;i++)
		{
			if(s.charAt(i)==' ' && s.charAt(i+1)!=' ') 
			{
				count++;
			}
		}
		return s.charAt(0)==' ' ? count :count+1;  
	}
	public static String[] split(String s)
	{
		int n=countWords(s);
		String t="";
		String[] ar=new String[n];
		int j=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)!=' ')
			{
				t=t+s.charAt(i);
			}
			else if(t.length()>0)
			{
				ar[j]=t;
				j++;
				t="";
						
			}
		}
		ar[j]=t;
		return ar;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine().trim();

		String [] res=split(s);	
		for(int i=0;i<res.length;i++)
		{
			System.out.println(res[i]);
		}	
	}
}
//program to print each word in the string on a new line