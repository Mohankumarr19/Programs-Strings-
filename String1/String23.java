package String1;
import java.util.Scanner;
public class String23 {
	public static String findString(String s,String t)
	{
		int i=0,j=0;
		while(i<s.length() && j<t.length())
		{
			if(s.charAt(i)==t.charAt(j))
			{
				j++;
				i++;
			}
			else
			{
			    i++;
			}
		}
		return j==t.length() ? "yes" : "no";
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		String t=scanner.nextLine();
		String res=findString(s,t);
		System.out.println(res);		
	}
}
//Program to two string s and t check whether string t can be found  as a subsequence in a string
//input :hereiamstackerrank
//hackerrank
//output:yes
