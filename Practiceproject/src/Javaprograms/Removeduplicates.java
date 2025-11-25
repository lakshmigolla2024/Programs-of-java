package Javaprograms;

public class Removeduplicates {

	public static void main(String[] args) {
		String reverse="Announcement";
		String result="";
		for(int i=0;i<reverse.length();i++) {
		String ch=""+reverse.charAt(i);
			if(result.contains(ch)) {
				continue;
			}
			result+=ch;
		}
System.out.println(result);
	}

}
