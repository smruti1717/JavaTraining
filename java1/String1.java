package java1;

public class String1 {
	public static void main(String[] args) {
		String str1="Smruti";
		System.out.println(str1.length());
		System.out.println(str1.charAt(str1.length()-1));
		System.out.println(str1.toLowerCase());
		System.out.println(str1.toUpperCase());
		
		String str2="IronMan";
		System.out.println(str2.contains("man"));
		System.out.println(str2.startsWith("I"));
		System.out.println(str2.endsWith("N"));
		System.out.println(str2.replace("o", "a"));
		
		
		
	}

}
