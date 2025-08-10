import java.util.ArrayList;

public class AL6 {

	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList<>();
		
		al.add("Red");
		al.add("Green");
		al.add("Orange");
		al.add("White");
		al.add("Black");
		
		System.out.println(al);
		
		al.remove("Orange");
		System.out.println(al);
	}
	

}
