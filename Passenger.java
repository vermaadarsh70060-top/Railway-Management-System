public class Passenger {

    private int passengerId;
    private String name;
    private int age;
    private String gender;
    private String mobile;


    // Constructor
    public Passenger(int passengerId, String name, int age,
                     String gender, String mobile) {

        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.mobile = mobile;
    }


    // Passenger ID
    public int getPassengerId() {
        return passengerId;
    }


    // Passenger Name
    public String getPassengerName() {
        return name;
    }


    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }


    public String getGender() {
        return gender;
    }




    public String getMobile() {
        return mobile;
    }



// Avinash Vermaq edhiudffv edujfned jiidd j

    // Display Passenger
    public void displayPassenger() {

        System.out.println("\n================================");
        System.out.println("       PASSENGER DETAILS");
        System.out.println("================================");

        System.out.println("Passenger ID   : " + passengerId);
        System.out.println("Name           : " + name);
        System.out.println("Age            : " + age);
        System.out.println("Gender         : " + gender);
        System.out.println("Mobile         : " + mobile);

        System.out.println("================================");
    }
}