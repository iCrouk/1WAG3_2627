package azalpena.maltuna.eus;

import java.util.ArrayList;

public class ArrayListUD6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> izenak = new ArrayList<>();
		
		izenak.add(null);
		izenak.add("Ion");
		izenak.add("Mounir");
		izenak.add("Lander");
		izenak.add("Oinatz");
		izenak.add("Yeray");
		izenak.add("Julen");
		izenak.add("Nagore");
		izenak.add("Izaro");
		izenak.add("Nora");
		izenak.add("Jurgi");
		izenak.add("Ion");
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
		izenak.forEach(System.out::println);
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
		System.out.println(izenak.get(0));
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
		izenak.addFirst("Lehena");
		izenak.forEach(System.out::println);
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++");
	}

}
