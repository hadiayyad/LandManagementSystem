import java.util.Scanner;

public class testing {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Province province = new Province(5,"Bekaa");
		Construction con1 = new Construction();
		Construction con2 = new Construction();
		Agriculture agr1 = new Agriculture();
		Agriculture agr2 = new Agriculture();
		
		System.out.println("Register first Construction land:");
		registerConstructionLand(con1);
		System.out.println();
		
		System.out.println("Register second Construction land: ");
		registerConstructionLand(con2);
		System.out.println();
		
		System.out.println("Register first Agriculture land: ");
		registerAgricultureLand(agr1);
		System.out.println();
		
		System.out.println("Register second Agriculture land: ");
		registerAgricultureLand(agr2);
		System.out.println();
		
		System.out.println();
		
		System.out.println("Checking if province is full -->"+province.isFull());
		System.out.println("Adding lands into province database...");
		province.addAnestheticLand(con1);
		province.addAnestheticLand(con2);
		province.addAnestheticLand(agr1);
		province.addAnestheticLand(agr2);
		System.out.println("done!");
		System.out.println("Displaying all lands in "+province.getName()+" province:");
		province.displayAllLands();
		
		System.out.println();
		
		System.out.println("There are "+province.findNumberOfAgricultureLands()+" agriculture lands in "+province.getName());
		System.out.println("There are "+province.findNumberOfConstructionLands()+" construction lands in "+province.getName());
		
		System.out.println();
		System.out.println("Please enter the id of the land you're searching for: ");
		int id = sc.nextInt();
		int index = province.searchLandById(id);
		if(index == -1) {
			System.out.println("ID is either wrong or land doesnt exist.");
		} else {
			System.out.println("Land is present at index "+index+" of the land list.");
		}
		System.out.println();
		
		System.out.println("Please enter the ID of the land you want to split, and the ID of the new land to be created, the percentage: ");
		System.out.println("Old land ID: ");
		int oldId = sc.nextInt();
		System.out.println("New land ID: ");
		int newId = sc.nextInt();
		System.out.println("Percentage: ");
		double percent = sc.nextDouble();
		
		System.out.println();
		
		System.out.println("Please enter the IDs of the land you want to merge:");
		System.out.println("ID 1: ");
		int id1 = sc.nextInt();
		System.out.println("ID 2: ");
		int id2 = sc.nextInt();
		boolean merge = province.mergeTwoLands(id1, id2);
		if(merge) {
			System.out.println("Merged successfully!");
		} else {
			System.out.println("There is an error!");
		}
		
		
		
		System.out.println();
		System.out.println("Storing data locally...");
		province.storeData("AgricultureLands.txt","ConstructionLands.txt");
		System.out.println("Success.");
		
		System.out.println();
		System.out.println();
		
		System.out.println("Retrieving Agriculture info from local files: ");

		Agriculture[] agrList = province.TakeAgricultureInfoFromFile("AgricultureLands.txt");
		for(int i=0; i<agrList.length;i++) {
			agrList[i].display();
		}
		
		System.out.println();
		System.out.println();
		System.out.println("Retrieving Construction info from local files: ");
		Construction[] conList = province.TakeConstructionInfoFromFile("ConstructionLands.txt");
		for(int i=0;i<conList.length;i++) {
			conList[i].display();
		}
		
		System.out.println();
		System.out.println();
		System.out.println("Enter id of agriculture land: ");
		int agrId = sc.nextInt();
		System.out.println("Price of agriculture land of id "+agrId+": "+province.PriceOfAgricultureLandById("AgricultureLands.txt", agrId));
		
		System.out.println();
		System.out.println();
		System.out.println("Enter ID of construction land: ");
		int conId = sc.nextInt();
		System.out.println("Price of construction land of id "+conId+": "+province.priceOfConstructionLandById("ConstructionLands.txt", conId));
		
		System.out.println();
		System.out.println();
		System.out.println("Enter ID of land: ");
		int landId = sc.nextInt();
		System.out.println("Price of land in land list of id "+landId+": "+province.secondMethodToFindPriceOfLandById(landId));
	}
	
	static void registerConstructionLand(Construction con) {
		con.ReadDetailsOfConstructionLand();

	}
	
	static void registerAgricultureLand(Agriculture agr) {
		agr.ReadAnestheticLandInformation();
	}
	
	

}
