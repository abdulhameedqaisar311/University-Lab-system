public class LabDemo {
public static void main(String[] args) {
	System.out.println("==============================");
	System.out.println("    University Lab System");
	System.out.println("==============================");

	Date d1=new Date(10,3,2026);
        Lab lab1 =new Lab("COMSATS","CS","C","OOP Lab",40,10,d1);
        System.out.println("Lab 1 created using full constructor");
	System.out.println(lab1);
	System.out.println("------------------------------------");

	Lab lab2=new Lab("COMSATS","Software Engineering","A");
	lab2.setLabName("Programming Lab");
	lab2.setTotalComputers(35);
	lab2.setBookedComputers(5);
        Date d2=new Date(12,3,2026);
	lab2.setLabDate(d2);

        System.out.println("\nLab 2 created using Overloaded Constructor");
        System.out.println(lab2);
        System.out.println("------------------------------------");

        
        Lab lab3=new Lab();
        System.out.println("\nLab 3 created using Default Constructor");
        System.out.println(lab3);
        System.out.println("------------------------------------");

        
        System.out.println("\nCreating Lab 4 using Copy Constructor from Lab 1...\n");
        Lab lab4=new Lab(lab1);
        System.out.println(lab4);

        
        System.out.println("\n====================================");
        System.out.println("BOOKING OPERATIONS");
        System.out.println("====================================");

        System.out.println("\nBooking 5 computers in Programming Lab...");
        lab1.bookComputers(5);
        System.out.println("\nCancelling 3 computers from Programming Lab...");
        lab1.cancelBooking(3);

        System.out.println("\nUpdated Lab Details:\n");
        System.out.println(lab1);

        
        System.out.println("\n====================================");
        System.out.println("COMPARING LAB OBJECTS");
        System.out.println("====================================");
        System.out.println("\nComparing Lab1 and Lab4...");
        if(lab1.equals(lab4))
            System.out.println("\nResult: Both labs are equal.");
        else
            System.out.println("\nResult: Labs are not equal.");
	System.out.println("\nComparing Lab1 and Lab2");
	if(lab1.equals(lab2))
	System.out.println("\nResult: Both Labs are equal");
	else
	System.out.println("\nResult: Labs are not equal");

        
        System.out.println("\n====================================");
        System.out.println("TOTAL LAB OBJECTS CREATED");
        System.out.println("====================================");

        System.out.println("\nTotal Labs Created: " + Lab.getlabs());

        System.out.println("\n====================================");
        System.out.println("       PROGRAM EXECUTION END");
        System.out.println("====================================");
}
}