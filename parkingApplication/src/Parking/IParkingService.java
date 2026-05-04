package Parking;

import java.util.ArrayList;

public interface IParkingService {

    void addVehicle(Vehicle v);

    ArrayList<Vehicle> viewVehicles();

    void updateVehicle(int id, String newNumber);

    void deleteVehicle(int id);
}