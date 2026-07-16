package edicola;

import java.util.Scanner;

public class EdicolaTest {

	public static void main(String[] args) {
		Edicola edicola = new Edicola();
		char finale;
		Scanner input = new Scanner(System.in);
		boolean finito=true;
		System.out.println("----------------------------\n          BENVENUTO\n----------------------------\n");
		do {
		edicola.inserisci();
		System.out.print("\n----------------------------\nVuoi inserire ancora (S/N)?: ");
		 finale=input.nextLine().toUpperCase().charAt(0);
		 switch(finale) {
		 case 'N':finito=false;
		 }
		 }while(finito);
		edicola.display();
		input.close();
		System.exit(0);
	}
}
