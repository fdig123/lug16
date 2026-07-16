package edicola;

import java.util.ArrayList;
import java.util.Scanner;

public class Edicola {
	private int copieRicevute, copieVendute, copieRese,j=0,copieTot,copieVenduteTot;
	private ArrayList<Integer> ricordaVendite = new ArrayList<>();
    private ArrayList<String> ricordaNome = new ArrayList<>();
	private double guadagnoComplessivo, guadagnoConAggio, prezzo, aggio;
	private String nomePubblicazione;
	Scanner inputNumeri = new Scanner(System.in);
	Scanner inputNomi = new Scanner(System.in);
	// setter e getter

	public void setNomePubblicazione(String nomePubblicazione) {
		boolean stop = true;
		do {
			if (nomePubblicazione.length() > 0 && nomePubblicazione.length() < 25) {
				this.nomePubblicazione = nomePubblicazione;
				stop = false;
			} else {
				System.out.print("Il nome è troppo lungo o inesistente; reinserire: ");
				nomePubblicazione = inputNomi.nextLine();
			}
		} while (stop);
	}

	public String getNomePubblicazione() {
		return nomePubblicazione;
	}

	public void setCopieRicevute(int copieRicevute) {
		boolean stop = true;
		do {
			if (copieRicevute > 0) {
				this.copieRicevute = copieRicevute;
				stop = false;
			} else {
				System.out.print("Numero di copie non valido; reinserire: ");
				copieRicevute = inputNumeri.nextInt();
			}
		} while (stop);
	}

	public int getCopieRicevute() {
		return copieRicevute;
	}

	public void setCopieVendute(int copieVendute) {
		boolean stop = true;
		do {
			if (copieVendute <= getCopieRicevute() && copieVendute >= 0) {
				this.copieVendute = copieVendute;
				stop = false;
			} else {
				System.out.print("Numero di copie vendute non valido; reinserire: ");
				copieVendute = inputNumeri.nextInt();
			}
		} while (stop);
	}

	public int getCopieVendute() {
		return copieVendute;
	}

	public void setCopieRese(int copieRese) {
		boolean stop = true;
		do {
			if (copieRese >= 0 && copieRese <= getCopieVendute()) {
				this.copieRese = copieRese;
				stop = false;
			} else {
				System.out.print("Numero di copie rese non valido; reinserire: ");
				copieRese = inputNumeri.nextInt();
			}
		} while (stop);
	}

	public int getCopieRese() {
		return copieRese;
	}

	public void setPrezzo(double prezzo) {
		boolean stop = true;
		do {
			if (prezzo >= 0) {
				this.prezzo = prezzo;
				stop = false;
			} else {
				System.out.print("Prezzo non valido; reinserire: ");
				prezzo = inputNumeri.nextDouble();
			}
		} while (stop);
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setAggio(double aggio) {
		boolean stop = true;
		do {
			if (aggio >= 0 && aggio < 20) {
				this.aggio = aggio;
				stop = false;
			} else {
				System.out.print("Percentuale di aggio non valida; reinserire: ");
				aggio = inputNumeri.nextDouble();
			}
		} while (stop);
	}

	public double getAggio() {
		return aggio;
	}

	public void calcoli() {
		ricordaVendite.add((getCopieRicevute()-getCopieVendute())+getCopieRese());
		ricordaNome.add(getNomePubblicazione());
		j++;		
		guadagnoComplessivo += (getCopieVendute() - getCopieRese()) * getPrezzo();
		guadagnoConAggio += ((getCopieVendute() - getCopieRese()) * getPrezzo()) * (getAggio() / 100);
		copieTot+=getCopieRicevute();
		copieVenduteTot+=getCopieVendute();
	}

	public void inserisci() {
		System.out.print("Inserisci il nome della pubblicazione: ");
		setNomePubblicazione(inputNomi.nextLine());
		System.out.print("\nInserisci il prezzo della pubblicazione: ");
		setPrezzo(inputNumeri.nextDouble());
		System.out.print("\nInserisci l'aggio della pubblicazione: ");
		setAggio(inputNumeri.nextDouble());
		System.out.print("\nInserisci la quantità di copie ricevute della pubblicazione: ");
		setCopieRicevute(inputNumeri.nextInt());
		System.out.print("\nInserisci la quantità di copie vendute della pubblicazione: ");
		setCopieVendute(inputNumeri.nextInt());
		System.out.print("\nInserisci la quantità di copie rese della pubblicazione: ");
		setCopieRese(inputNumeri.nextInt());
		calcoli();
	}

	public void display() {
		System.out.println("----------------------------");
		System.out.println("\nLe copie ricevute totali sono: "+copieTot);
		System.out.println("\nLe copie vendute totali sono: "+copieVenduteTot);
		System.out.println("\nLe copie da restituire per prodotto sono:");
		for(int i=0;i<ricordaNome.size();i++) {
			System.out.println(ricordaNome.get(i)+": "+ricordaVendite.get(i));
		}
		System.out.println("\nIl guadagno complessivo è di "+guadagnoComplessivo+"€");
		System.out.println("\nIl guadagno al venditore con aggio è di "+guadagnoConAggio+"€");
	}

}
