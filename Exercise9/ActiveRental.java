import java.time.LocalDateTime;

public class ActiveRental {
    private String bikeID;
    private String userEmail;
    private  LocalDateTime tripStartTime;

    public ActiveRental(String bikeID, String userEmail, LocalDateTime  tripStartTime){
        this.bikeID = bikeID;
        this.userEmail = userEmail;
        this.tripStartTime = tripStartTime;
    }

public ActiveRental(){
}
public String getbikeID(){
    return bikeID;
}
public String getuserEmail(){
    return userEmail;
}
public LocalDateTime gettripStartTime(){
    return tripStartTime;
}

 @Override
    public String toString() {
        return "ActiveRental{" +
                "bikeID='" + bikeID + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", tripStartTime=" + tripStartTime +
                '}';
    }
}