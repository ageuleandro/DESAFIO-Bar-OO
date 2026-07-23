package application;
import java.util.Scanner;
import entities.Bill;

public class Main {

	public static void main(String[] args) {
		
		char sexo;
		int cerveja;
		int refrigentante;
		int espetinhos;
				
		Scanner sc = new Scanner(System.in);
		
		Bill bill = new Bill();
		
		System.out.print("Sexo: ");
		sexo = sc.nextLine().charAt(0);
		bill.setGender(sexo);
		
		
		System.out.print("Quantidade de cervejas: ");
		cerveja = sc.nextInt();
		bill.setBeer(cerveja);
		
		System.out.print("Quantidade de refrigerantes: ");
		refrigentante = sc.nextInt();
		bill.setSoftDrink(refrigentante);
		
		System.out.print("Quantidade de espetinhos: ");
		espetinhos = sc.nextInt();
		bill.setBarbecue(espetinhos);
		
		System.out.println("RELATORIO");
		
		System.out.printf("Consumo = R$ %.2f %n",bill.feeding());
		
			if((bill.feeding()) < 30) {
				System.out.printf("Couvert = R$ %.2f %n",bill.cover());
			}
			else {
				System.out.println("Isento de Couvert");
			}
				
		System.out.printf("Ingresso = R$ %.2f %n%n",bill.ticket());
		
		System.out.printf("Valor a pagar = R$ %.2f %n",bill.total());
		
		
		sc.close();
		

	}

}
