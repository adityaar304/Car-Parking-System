package Parking;


	import java.util.Scanner;

	public class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        ParkingServiceImpl service = new ParkingServiceImpl();

	        while (true) {
	            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
	            System.out.print("Enter choice: ");
	            int ch = sc.nextInt();

	            switch (ch) {
	                case 1:
	                    System.out.print("Enter car ID: ");
	                    int id = sc.nextInt();
	                    System.out.print("Enter car Number: ");
	                    String num = sc.next();
	                    System.out.print("Enter car Type: ");
	                    String type = sc.next();

	                    service.addVehicle(new Vehicle(id, num, type));
	                    break;

	                case 2:
	                    if (service.viewVehicles().isEmpty()) {
	                        System.out.println("No Vehicles Found");
	                    } else {
	                        for (Vehicle v : service.viewVehicles()) {
	                            System.out.println(v);
	                        }
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter ID: ");
	                    int uid = sc.nextInt();
	                    System.out.print("Enter New Number: ");
	                    String newNum = sc.next();

	                    service.updateVehicle(uid, newNum);
	                    break;

	                case 4:
	                    System.out.print("Enter ID: ");
	                    int did = sc.nextInt();

	                    service.deleteVehicle(did);
	                    break;

	                case 5:
	                    System.exit(0);
	            }
	        }
	    }

	}


