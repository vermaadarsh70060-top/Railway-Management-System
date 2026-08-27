public class Booking {

    private int pnr;
    private Passenger passenger;
    private Train train;
    private String journeyDate;
    private String coach;
    private String seatNumber;


    public Booking(int pnr,
                   Passenger passenger,
                   Train train,
                   String journeyDate,
                   String coach,
                   String seatNumber) {

        this.pnr = pnr;
        this.passenger = passenger;
        this.train = train;
        this.journeyDate = journeyDate;
        this.coach = coach;
        this.seatNumber = seatNumber;
    }


    public int getPNR() {

        return pnr;
    }


    public void displayTicket() {

        System.out.println("\n====================================");
        System.out.println("          RAILWAY TICKET");
        System.out.println("====================================");

        System.out.println("PNR Number      : " + pnr);

        System.out.println("Passenger Name  : "
                + passenger.getPassengerName());

        System.out.println("Train Number    : "
                + train.getTrainNumber());

        System.out.println("Train Name      : "
                + train.getTrainName());

        System.out.println("From            : "
                + train.getSource());

        System.out.println("To              : "
                + train.getDestination());

        System.out.println("Journey Date    : "
                + journeyDate);

        System.out.println("Coach           : "
                + coach);

        System.out.println("Seat Number     : "
                + seatNumber);

        System.out.println("Fare            : "
                + train.getFare());

        System.out.println("Status          : Confirmed");

        System.out.println("====================================");
    }
}