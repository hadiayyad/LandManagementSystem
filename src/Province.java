import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Province {
    private String name;
    private int numberOfAnestheticLands;
    private AnestheticLand[] L;

    public Province(int size, String s) {
        this.name = s;
        this.numberOfAnestheticLands = 0;
        this.L = new AnestheticLand[size];
    }

    public boolean isFull() {
        return this.numberOfAnestheticLands == this.L.length;
    }

    public boolean isEmpty() {
        return this.numberOfAnestheticLands == 0;
    }
    
    public String getName() {
    	return this.name;
    }
    
    public void setName(String n) {
    	this.name = n;
    }
    
 
    public boolean addAnestheticLand(AnestheticLand land) {
        if (!isFull()) {
            this.L[numberOfAnestheticLands++] = land;
            return true;
        }
        return false;
    }

    public boolean deleteAnestheticLand(int idland) {
        int index = searchLandById(idland);
        if (index != -1) {
            for (int i = index; i < numberOfAnestheticLands - 1; i++) {
                this.L[i] = this.L[i + 1];
            }
            this.L[--numberOfAnestheticLands] = null;
            return true;
        }
        return false;
    }

    public int searchLandById(int id) {
        for (int i = 0; i < numberOfAnestheticLands; i++) {
            if (this.L[i].getIdOfLand() == id) {
                return i;
            }
        }
        return -1;
    }

    public void displayAllLands() {
        for (int i = 0; i < numberOfAnestheticLands; i++) {
            this.L[i].display();;
        }
    }

    public int findNumberOfAgricultureLands() {
        int count = 0;
        for (int i = 0; i < numberOfAnestheticLands; i++) {
            if (this.L[i] instanceof Agriculture) {
                count++;
            }
        }
        return count;
    }

    public int findNumberOfConstructionLands() {
        int count = 0;
        for (int i = 0; i < numberOfAnestheticLands; i++) {
            if (this.L[i] instanceof Construction) {
                count++;
            }
        }
        return count;
    }

    public boolean updateLandInformation(int idLand) {
        int index = searchLandById(idLand);
        if (index != -1) {
            AnestheticLand land = this.L[index];
            land.ReadAnestheticLandInformation();
            return true;
        }
        return false;
    }

    public boolean mergeTwoLands(int idOfLand1, int idOfLand2) {
        int index1 = searchLandById(idOfLand1);
        int index2 = searchLandById(idOfLand2);
        if (index1 != -1 && index2 != -1) {
            AnestheticLand land1 = this.L[index1];
            AnestheticLand land2 = this.L[index2];
            land1.setArea(land1.getArea() + land2.getArea());
            deleteAnestheticLand(idOfLand2);
            return true;
        }
        return false;
    }

    
 
    public void storeData(String AgrFileName, String ConFileName) {
    	try {
    		FileOutputStream fosAgr = new FileOutputStream(AgrFileName);
    		ObjectOutputStream oosAgr = new ObjectOutputStream(fosAgr);
    		
    		FileOutputStream fosCon = new FileOutputStream(ConFileName);
    		ObjectOutputStream oosCon = new ObjectOutputStream(fosCon);
    		
    		for(int i = 0; i<numberOfAnestheticLands; i++) {
    			if(L[i] instanceof Agriculture) {
    				oosAgr.writeObject(L[i]);
    			}
    			if(L[i] instanceof Construction) {
    				oosCon.writeObject(L[i]);
    			}
    			
    		}
    		
    		oosAgr.close();
			oosCon.close();
    	} catch(IOException e) {
    		e.printStackTrace();
    	}
    }
    
    public  Agriculture[] TakeAgricultureInfoFromFile(String filName) {
    	int agrLength = 0;
    	for(int i= 0; i<numberOfAnestheticLands ; i++) {
    		if(L[i] instanceof Agriculture) {
    			agrLength++;
    		}
    	}
    	Agriculture[] agrArray = new Agriculture[agrLength];
    	try {
    		FileInputStream fis = new FileInputStream(filName);
    		ObjectInputStream ois = new ObjectInputStream(fis);
    		
    		for(int i =0;i<agrLength ; i++) {
    			agrArray[i] = (Agriculture) ois.readObject();
    		}
    		ois.close();
    		fis.close();
    	} catch(IOException | ClassNotFoundException e) {
    		e.printStackTrace();
    	}
    	return agrArray;
    }
   
    public  Construction[] TakeConstructionInfoFromFile(String filName) {
    	int conLength = 0;
    	for(int i= 0; i<numberOfAnestheticLands ; i++) {
    		if(L[i] instanceof Construction) {
    			conLength++;
    		}
    	}
    	Construction[] conArray = new Construction[conLength];
    	try {
    		FileInputStream fis = new FileInputStream(filName);
    		ObjectInputStream ois = new ObjectInputStream(fis);
    		
    		for(int i =0;i<conLength ; i++) {
    			conArray[i] = (Construction) ois.readObject();
    		}
    		ois.close();
    		fis.close();
    	} catch(IOException | ClassNotFoundException e) {
    		e.printStackTrace();
    	}
    	return conArray;
    }
 
    public double PriceOfAgricultureLandById(String filName, int id) {
        Agriculture[] agrArray = TakeAgricultureInfoFromFile(filName);
        for(int i =0; i<agrArray.length;i++) {
        	if(agrArray[i].getIdOfLand() == id) {
        		return (agrArray[i].getArea() * agrArray[i].getPriceOfOneMeter());
        	}
        }
        return -1.0;
    }

    public double priceOfConstructionLandById(String filName, int id) {
        Construction[] conArray = TakeConstructionInfoFromFile(filName);
        for(int i =0;i<conArray.length;i++) {
        	if(conArray[i].getIdOfLand() == id) {
        		return (conArray[i].getArea() * conArray[i].getPriceOfOneMeter());
        	}
        }
        return -1.0;
    }

    public double secondMethodToFindPriceOfLandById(int id) {
        for (int i = 0; i < numberOfAnestheticLands; i++) {
            if (L[i].getIdOfLand() == id) {
                return (L[i].getArea() * L[i].getPriceOfOneMeter());
            }
        }
        return -1.0;
    }
}