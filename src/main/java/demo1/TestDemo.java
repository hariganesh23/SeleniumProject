package demo1;

public class TestDemo {

	public static void main(String[] args) {
		String input= "Madam";

		boolean isPal= isPalindrome(input);

		if(isPal) {
			System.out.println("entered number is palidrome");
		}
		else {
			System.out.println("entered number is not palidrome");
		}


	}

	public static boolean isPalindrome(String input) {
		input = input.toLowerCase();
		String reverseSring =""  ;

		for (int i = input.length()-1; i >= 0; i--) {
			reverseSring += input.charAt(i);
		}

		System.out.println(reverseSring);

		return input.equalsIgnoreCase(reverseSring);

	}

}
