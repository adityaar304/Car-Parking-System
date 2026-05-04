package Parking;

import java.util.ArrayList;

public class ParkingServiceImpl implements IParkingService {
	ArrayList<Vehicle> list = new ArrayList<>();

    // CREATE
    public void addVehicle(Vehicle v) {
        list.add(v);
        System.out.println("Vehicle Added");
    }

    // READ
    public ArrayList<Vehicle> viewVehicles() {
        return list;
    }

    // UPDATE
    public void updateVehicle(int id, String newNumber) {
        for (Vehicle v : list) {
            if (v.id == id) {
                v.number = newNumber;
                System.out.println("Updated Successfully");
                return;
            }
        }
        System.out.println("Vehicle Not Found");
    }

    // DELETE
    public void deleteVehicle(int id) {
        for (Vehicle v : list) {
            if (v.id == id) {
                list.remove(v);
                System.out.println("Deleted Successfully");
                return;
            }
        }
        System.out.println("Vehicle Not Found");
    }
	

}
