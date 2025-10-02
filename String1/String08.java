package String1;
import java.util.Scanner;
public class String08 {
	public static int countConsants(String s)
	{
		int vc=0,cc=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A' && ch<='Z' || ch>='a' && ch<='z')
			{
				if(!(ch == 'a'  || ch=='e' || ch=='i' || ch=='o' || ch=='u' || 
					ch == 'A'  || ch=='E' || ch=='I' || ch=='O' || ch=='U'))
				{
					cc++;
				}
				else
				{
					vc++;
				}
			}	
		}
		return cc;
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		int res=countConsants(s);
		System.out.println(res);
	}
}
// count the number of consants in a string