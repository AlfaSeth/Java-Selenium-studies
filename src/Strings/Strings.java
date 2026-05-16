package Strings;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//string is an object that represents sequence of characters

		//Duplicate string will refer to original string
	//	String s1 = "Martins Jekabsons Java Training";
		String s4 = "Hallo";
		
		
		//When using new you specifically ask to create new string
		String s2 = new String("Hallo World!");
		String s3 = new String("Hallo world!");
		
		String s = "Martins Jekabsons Java Training";
		String[] splittedString  = s.split("Jekabsons");
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1]);
		System.out.println(splittedString[1].trim());
		for(int i = 0; i<s.length(); i++)
		{
			System.out.println(s.charAt(i));
			System.out.println(s2);
			System.out.println(s3);
			System.out.println(s4);
		
		}

	}
}
