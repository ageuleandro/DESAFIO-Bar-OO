package entities;

public class Bill {
	
	private char gender;
	private int beer;
	private int barbecue;
	private int softDrink;
	
	public double feeding() {
		double totalBeer = 5 * beer;
		double totalBarb = barbecue * 7;
		double totalSoft = softDrink * 3;
		double total = (totalBeer + totalBarb + totalSoft);
		return total;	
		
	}
	
	public double ticket() {
	
		if (this.gender == 'M' || this.gender == 'm') {
			double ticket = 10.0;
			return ticket;
		}
		else if (this.gender == 'F' || this.gender == 'f') {
			double ticket = 8.0;
			return ticket;
		}
		else {
			double ticket = 0;
			return ticket;
		}
		
	}
	
		public double cover() {
			if (this.feeding() < 30) {
				double couvert = 4.0;
				return couvert;
			}
			else {
				double couvert = 0;
				return couvert;
							
			}
			
		
	}
	
	public double total() {
		double total = (this.cover() + this.feeding() + this.ticket());
		return total;
				
	}
	
	public void setGender(char gender) {
		this.gender = gender;
	}
	public char getGender() {
		return this.gender;
	}
	
	
	public void setBeer(int beer) {
		this.beer = beer;
	}
	public int getBeer() {
		return this.beer;
	}
	
	
	public void setBarbecue(int barbecue) {
		this.barbecue = barbecue;
	}
	public int getBarbecue() {
		return this.barbecue;
	}
	
	
	public void setSoftDrink(int softDrink) {
		this.softDrink = softDrink;
	}
	public int getSoftDrink() {
		return this.softDrink;
	}

}
