import java.util.ArrayList;
import java.util.Scanner;

public class RailwaySystem {

    ArrayList<Train> trainList = new ArrayList<>();
    ArrayList<Passenger> passengerList = new ArrayList<>();
    ArrayList<Booking> bookingList = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    FileManager fileManager = new FileManager();

    int pnrNumber = 1001;


    // ================= TRAIN MODULE =================


    public void addTrain() {

        System.out.println("\n========== ADD TRAIN ==========");

        System.out.print("Enter Train Number : ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Train Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Source : ");
        String source = sc.nextLine();

        System.out.print("Enter Destination : ");
        String destination = sc.nextLine();

        System.out.print("Enter Departure Time : ");
        String departure = sc.nextLine();

        System.out.print("Enter Arrival Time : ");
        String arrival = sc.nextLine();

        System.out.print("Enter Total Seats : ");
        int seats = sc.nextInt();

        System.out.print("Enter Fare : ");
        double fare = sc.nextDouble();


        Train train = new Train(
                number,
                name,
                source,
                destination,
                departure,
                arrival,
                seats,
                fare
        );


        trainList.add(train);

        System.out.println("Train Added Successfully");
        
         fileManager.saveData("TRAIN : " + number +
                              " | Name : " + name +
                                " | From : " + source +
                                " | To : " + destination);

    }



    public void viewAllTrains() {


        if(trainList.isEmpty()) {

            System.out.println("No Train Available");
            return;
        }


        for(Train t : trainList) {

            t.displayTrain();

        }

    }



    public Train findTrain(int number) {


        for(Train t : trainList) {

            if(t.getTrainNumber() == number) {

                return t;
            }
        }

        return null;

    }



    public void searchTrain() {


        System.out.print("Enter Train Number : ");

        int number = sc.nextInt();


        Train t = findTrain(number);


        if(t != null) {

            t.displayTrain();

        }
        else {

            System.out.println("Train Not Found");

        }

    }




    // ================= PASSENGER MODULE =================



    public void addPassenger() {


        System.out.println("\n========== ADD PASSENGER ==========");


        System.out.print("Enter Passenger ID : ");
        int id = sc.nextInt();

        sc.nextLine();


        System.out.print("Enter Name : ");
        String name = sc.nextLine();


        System.out.print("Enter Age : ");
        int age = sc.nextInt();

        sc.nextLine();


        System.out.print("Enter Gender : ");
        String gender = sc.nextLine();


        System.out.print("Enter Mobile : ");
        String mobile = sc.nextLine();



        Passenger p = new Passenger(
                id,
                name,
                age,
                gender,
                mobile
        );


        passengerList.add(p);


        System.out.println("Passenger Added Successfully");
         fileManager.saveData("PASSENGER : " + id +
             " | Name : " + name +
                    " | Mobile : " + mobile);
    }




    public void viewPassengers() {


        if(passengerList.isEmpty()) {

            System.out.println("No Passenger Available");
            return;

        }


        for(Passenger p : passengerList) {

            p.displayPassenger();

        }

    }




    public Passenger findPassenger(int id) {


        for(Passenger p : passengerList) {


            if(p.getPassengerId() == id) {

                return p;

            }

        }


        return null;

    }




    public void searchPassenger() {


        System.out.print("Enter Passenger ID : ");

        int id = sc.nextInt();



        Passenger p = findPassenger(id);



        if(p != null) {

            p.displayPassenger();

        }
        else {

            System.out.println("Passenger Not Found");

        }

    }




    // ================= TICKET BOOKING =================



    public void bookTicket() {


        System.out.println("\n========== BOOK TICKET ==========");


        System.out.print("Enter Passenger ID : ");

        int passengerId = sc.nextInt();



        Passenger passenger = findPassenger(passengerId);



        if(passenger == null) {

            System.out.println("Passenger Not Found");

            return;
        }



        System.out.print("Enter Train Number : ");

        int trainNumber = sc.nextInt();



        Train train = findTrain(trainNumber);



        if(train == null) {

            System.out.println("Train Not Found");

            return;
        }



        if(train.getAvailableSeats() <= 0) {

            System.out.println("No Seat Available");

            return;

        }


        sc.nextLine();


        System.out.print("Enter Journey Date : ");

        String date = sc.nextLine();



        System.out.print("Enter Coach Type : ");

        String coach = sc.nextLine();



        String seat = "S-" +
                (train.getTotalSeats()
                - train.getAvailableSeats() + 1);



        train.bookSeat();



        Booking booking = new Booking(
                pnrNumber++,
                passenger,
                train,
                date,
                coach,
                seat
        );



        bookingList.add(booking);



        System.out.println("Ticket Booked Successfully");


        booking.displayTicket();

    }





    public void viewTickets() {


        if(bookingList.isEmpty()) {

            System.out.println("No Ticket Available");

            return;
        }



        for(Booking b : bookingList) {

            b.displayTicket();

        }

    }

// ================= CANCEL TICKET =================


public void cancelTicket() {


    System.out.print("\nEnter PNR Number : ");

    int pnr = sc.nextInt();



    Booking cancelBooking = null;



    for(Booking b : bookingList) {


        if(b.getPNR() == pnr) {

            cancelBooking = b;

            break;
        }

    }



    if(cancelBooking == null) {


        System.out.println("Ticket Not Found");

        return;

    }



    bookingList.remove(cancelBooking);



    System.out.println("Ticket Cancelled Successfully");


   }
}