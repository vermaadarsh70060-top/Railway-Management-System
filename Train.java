public class Train {

    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int totalSeats;
    private int availableSeats;
    private double fare;

    // Constructor
    public Train(int trainNumber,
                 String trainName,
                 String source,
                 String destination,
                 String departureTime,
                 String arrivalTime,
                 int totalSeats,
                 double fare) {

        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.fare = fare;
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public double getFare() {
        return fare;
    }

    public void bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
        }
    }

    public void cancelSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    public void displayTrain() {

        System.out.println("\n======================================");
        System.out.println("            TRAIN DETAILS");
        System.out.println("======================================");

        System.out.println("Train Number      : " + trainNumber);
        System.out.println("Train Name        : " + trainName);
        System.out.println("Source            : " + source);
        System.out.println("Destination       : " + destination);
        System.out.println("Departure Time    : " + departureTime);
        System.out.println("Arrival Time      : " + arrivalTime);
        System.out.println("Total Seats       : " + totalSeats);
        System.out.println("Available Seats   : " + availableSeats);
        System.out.println("Fare              : " + fare);

        System.out.println("======================================");
    }
}







