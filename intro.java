package basic;
import java.util.*;


public class intro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Whats your name ? : ");
		String name= sc.nextLine();
		if(name.equals("Anstin") || name.equals("anstin"))
			System.out.println("You may enter");
		else
			System.out.println("You are Gay");
		sc.close();
	}

}
