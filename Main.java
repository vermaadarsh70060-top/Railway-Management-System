import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        RailwaySystem railway = new RailwaySystem();


        int choice;


        do {


            System.out.println("\n======================================");
            System.out.println("       RAILWAY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Train");
            System.out.println("2. View All Trains");
            System.out.println("3. Search Train");

            System.out.println("4. Add Passenger");
            System.out.println("5. View Passengers");
            System.out.println("6. Search Passenger");

            System.out.println("7. Book Ticket");
            System.out.println("8. View Tickets");
            System.out.println("9. Cancel Ticket");
            System.out.println("10. Exit");

            System.out.println("======================================");


            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();



            switch(choice) {



                case 1:

                    railway.addTrain();

                    break;



                case 2:

                    railway.viewAllTrains();

                    break;



                case 3:

                    railway.searchTrain();

                    break;



                case 4:

                    railway.addPassenger();

                    break;



                case 5:

                    railway.viewPassengers();

                    break;



                case 6:

                    railway.searchPassenger();

                    break;



                case 7:

                    railway.bookTicket();

                    break;



                case 8:

                    railway.viewTickets();

                    break;

               case 9:
                 railway.cancelTicket();

                 break;

                case 10:

                    System.out.println(
                    "Thank You For Using Railway Management System"
                    );
                      System.out.println("By Adarsh Verma");

                    break;
                    


                default:

                    System.out.println("Invalid Choice");

            }



        } while(choice != 10);



        sc.close();

    }

}