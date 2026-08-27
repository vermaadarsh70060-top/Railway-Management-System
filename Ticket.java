public class Ticket {

    private int pnrNumber;
    private Passenger passenger;
    private Train train;
    private String journeyDate;
    private String coachType;
    private String seatNumber;
    private String bookingStatus;

    // Constructor
    public Ticket(int pnrNumber,
                  Passenger passenger,
                  Train train,
                  String journeyDate,
                  String coachType,
                  String seatNumber,
                  String bookingStatus) {

        this.pnrNumber = pnrNumber;
        this.passenger = passenger;
        this.train = train;
        this.journeyDate = journeyDate;
        this.coachType = coachType;
        this.seatNumber = seatNumber;
        this.bookingStatus = bookingStatus;
    }

    // Getter Methods
    public int getPNR() {
        return pnrNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

    public String getJourneyDate() {
        return journeyDate;
    }

    public String getCoachType() {
        return coachType;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    // Setter
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    // Display Ticket
    public void displayTicket() {

        System.out.println("\n========================================");
        System.out.println("          RAILWAY TICKET");
        System.out.println("========================================");

        System.out.println("PNR Number      : " + pnrNumber);
        System.out.println("Passenger Name  : " + passenger.getPassengerName());
        System.out.println("Train Number    : " + train.getTrainNumber());
        System.out.println("Train Name      : " + train.getTrainName());
        System.out.println("Source          : " + train.getSource());
        System.out.println("Destination     : " + train.getDestination());
        System.out.println("Journey Date    : " + journeyDate);
        System.out.println("Coach Type      : " + coachType);
        System.out.println("Seat Number     : " + seatNumber);
        System.out.println("Fare            : " + train.getFare());
        System.out.println("Booking Status  : " + bookingStatus);

        System.out.println("========================================");
    }
}