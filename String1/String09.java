package String1;
import java.util.Scanner;
public class String09 {
	public static void  countAllCharacters(String s)
	{
		int vc=0,cc=0,nc=0,spc=0;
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
			else if(ch>='0' && ch<='9')
			{
				nc++;
			}
			else if(ch!=' ')
			{
				spc++;
			}
		}
		System.out.println("vowel count"+vc);
		System.out.println("consants count"+cc);
		System.out.println("numeric count"+nc);
		System.out.println("special character count"+spc);
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		countAllCharacters(s);		
	}
}
//Write a program to count the number of vowels,consants,numeric,special characters