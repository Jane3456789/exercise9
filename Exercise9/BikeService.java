import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class BikeService {
     private BikeDatabase bikeDatabase;
     private LinkedList<ActiveRental> activeRentalsList;
     private boolean locationValid;
 public BikeService(LinkedList<ActiveRental> activeRentalsList) {
        this.activeRentalsList = activeRentalsList;
        this.bikeDatabase = bikeDatabase;
        this.locationValid = false;
    }

public void removeTrip(String bikeID) {
    Iterator<ActiveRental> iterator = activeRentalsList.iterator();
    while (iterator.hasNext()) {
        ActiveRental rental = iterator.next();
        if (rental.getbikeID().equals(bikeID)) {
            iterator.remove();
            break;
        }
    }

    for (Bike bike : bikeDatabase.getBikes()) {
        if (bike.getBikeID().equals(bikeID)) {
            bike.setAvailable(true);
            bike.setLastUsedTime(LocalDateTime.now());
            System.out.println("Your trip has ended. Thank you for riding with us!");
            break;
        }
    }
}


 public String validateLocation(String location) {
        for (Bike bike : bikeDatabase.getBikes()) {
            if (bike.getLocation().equals(location) && bike.isAvailable()) {
                System.out.println("A bike is available at the location you requested.");
                this.locationValid = true;
                return bike.getBikeID();
            }
        }
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");
        this.locationValid = false;
        return null;
    }
    public boolean isLocationValid() {
        return locationValid;
    }
   public void reserveBike(String bikeID , String emailAddress) {
        if (bikeID == null) {
            System.out.println("Sorry, we're unable to reserve a bike at this time. Please try again later.");
            return;
        }
        for (Bike bike : bikeDatabase.getBikes()) {
            if (bike.getBikeID().equals(bikeID)) {
                LocalDateTime tripStartTime = LocalDateTime.now();
                bike.setAvailable(false);
                bike.setLastUsedTime(tripStartTime);
                System.out.println("Reserving the bike with the " + bikeID + ". Please following the on-screen instructions to locate the bike and start your pleasant journey.");
                ActiveRental activeRental = new ActiveRental(bikeID, emailAddress, tripStartTime);
                activeRentalsList.add(activeRental);
                break;
            }
        }
    }
    private void removeTrip(String bikeID,String emailAddress) {
        Iterator<ActiveRental> iterator = activeRentalsList.iterator();
        while (iterator.hasNext()) {
            ActiveRental rental = iterator.next();
            if (rental.getbikeID().equals(bikeID)) {
                iterator.remove();
                break;
            }
        }
        for (Bike bike : bikeDatabase.getBikes()) {
            if (bike.getBikeID().equals(bikeID)) {
                bike.setAvailable(true);
                bike.setLastUsedTime(LocalDateTime.now());
                System.out.println("Your trip has ended. Thank you for riding with us.");
                break;
            }
        }
    }
     public void viewActiveRentals() {
        if (activeRentalsList.isEmpty()) {
            System.out.println("No active rentals at the moment.");
            return;
        }
        System.out.println("Active rentals:");
        for (ActiveRental rental : activeRentalsList) {
            System.out.println("- Bike ID: " + rental.getbikeID() + ", Email: " + rental.getuserEmail() + ", Start Time: " + rental.gettripStartTime());
        }
    }

        public LinkedList<Bike> findAvailableBikes() {
        LinkedList<Bike> availableBikes = new LinkedList<>();
        for (Bike bike : bikeDatabase.getBikes()) {
            if (bike.isAvailable()) {
                availableBikes.add(bike);
            }
        }
        return availableBikes;
    }
    }

