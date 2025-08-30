import java.util.Scanner;

public class Construction extends AnestheticLand  {
private int numberOfLevels;
private String typeOfSoil;

public Construction() {
	super();
	this.numberOfLevels=0;
	this.typeOfSoil="";
}

public Construction(int Nb,String na,int id,double Ar,double pr,int nbLv,String soil) {
	super(na,Nb,id,Ar,pr);
	this.typeOfSoil=soil;
	this.numberOfLevels=nbLv;
}
public Construction(int t,String soil) {
	this.typeOfSoil=soil;
	this.numberOfLevels=t;
}

public int getNumberOfLevels() {
	return numberOfLevels;
}

public void setNumberOfLevels(int numberOfLevels) {
	this.numberOfLevels = numberOfLevels;
}

public String getTypeOfSoil() {
	return typeOfSoil;
}

public void setTypeOfSoil(String typeOfSoil) {
	this.typeOfSoil = typeOfSoil;
}

public void display() {
	System.out.println("Construction number of levels are "+numberOfLevels+" The type of the soil is"+typeOfSoil);
}

public void ReadDetailsOfConstructionLand() {
	super.ReadAnestheticLandInformation() ;
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter the number of level");
	int level=scan.nextInt();
	System.out.println("Enter the type of soil");
	String soil=scan.next();
}
public double PriceOfLand(){
	return getPriceOfOneMeter();
}



}
