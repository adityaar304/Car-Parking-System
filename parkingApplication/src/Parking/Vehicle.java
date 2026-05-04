package Parking;

public class Vehicle {

	    int id;
	    String number;
	    String type;

	    public Vehicle(int id, String number, String type) {
	        this.id = id;
	        this.number = number;
	        this.type = type;
	    }

	    public String toString() {
	        return "ID: " + id + " Number: " + number + " Type: " + type;
	    }
	}


