package String1;
public class String01 {
	public static void main(String[] args) {
		System.out.println(1+1);
		System.out.println("1"+1);
		System.out.println(1+"1");
		System.out.println("1"+"1");
		
		System.out.println(1+1+1);
		System.out.println(1+1+"1");
		System.out.println("1"+1+1);  //string is concat with 1  output is "111" not "12"
		System.out.println(1+"1"+1);
		System.out.println("1"+"1"+"1");

	}
}
