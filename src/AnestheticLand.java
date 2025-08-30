import java.util.Scanner;

public abstract class AnestheticLand extends Country implements LandPrice {
protected String NameOfPerson;
protected int idOfLand;
protected double area;
protected double PriceOfOneMeter;

public AnestheticLand() {
	this.NameOfPerson = "";
	this.idOfLand = 0;
	this.area = 0;
	this.PriceOfOneMeter = 0;
}

public AnestheticLand(String nameofperson, int NumberOfCountry, int idOfLand, double Area,double PriceOfOneMeter) {
	
	this.NameOfPerson=nameofperson;
	this.idOfLand=idOfLand;
	this.area=Area;
	this.PriceOfOneMeter=PriceOfOneMeter;
	super.CountryNumber=NumberOfCountry;
	
}

public  AnestheticLand(AnestheticLand L) {
	this.area=L.area;
	this.idOfLand=L.idOfLand;
	this.PriceOfOneMeter=L.PriceOfOneMeter;
	this.NameOfPerson=L.NameOfPerson;
}

public String getNameOfPerson() {
	return NameOfPerson;
}

public void setNameOfPerson(String nameOfPerson) {
	NameOfPerson = nameOfPerson;
}

public int getIdOfLand() {
	return idOfLand;
}

public void setIdOfLand(int idOfLand) {
	this.idOfLand = idOfLand;
}

public double getArea() {
	return area;
}

public void setArea(double area) {
	this.area = area;
}

public double getPriceOfOneMeter() {
	return PriceOfOneMeter;
}

public void setPriceOfOneMeter(double priceOfOneMeter) {
	PriceOfOneMeter = priceOfOneMeter;
}

public void display() {
	System.out.println("AnestheticLand [NameOfPerson=" + NameOfPerson + ", idOfLand=" + idOfLand 
	+ ", area=" + area+ ", PriceOfOneMeter=" + PriceOfOneMeter + "]");
}

public void ReadAnestheticLandInformation() {
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter the name :");
	String name=scan.nextLine();
    System.out.println("Enter the id of the land :");
    int id=scan.nextInt();
    System.out.println("Enter the are of the land : ");
    double are=scan.nextDouble();
    System.out.println("Enter the price of one meter: ");
    double price=scan.nextDouble();
}



}
