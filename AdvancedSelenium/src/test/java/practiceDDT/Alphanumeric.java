package practiceDDT;

public class Alphanumeric {

	public static void main(String[] args) {
		// Generating Alphanumeric Characters randomly 
		
		int n=10;//Maximum length of number which can be generated 
		
		//Characters from which the random characters can be picked 
		String Alphanum="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		
		//Create StringBuilder of size of Alphanum
		StringBuilder sb=new StringBuilder(n);
		
		for(int i=0;i<n;i++) {
			int index=(int)(Alphanum.length()*Math.random());
			sb.append(Alphanum.charAt(index)); 
		}
		System.out.println(sb);

	}

}
