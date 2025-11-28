import java.util.Scanner;


abstract class Transport {
    String passengerName;
    String destination;

    Transport(String passengerName, String destination) {
        this.passengerName = passengerName;
        this.destination = destination;
    }

    
    abstract void bookTicket();
}


class Bus extends Transport {
    Bus(String passengerName, String destination) {
        super(passengerName, destination);
    }

    @Override
    void bookTicket() {
        System.out.println("Bus Ticket Booked for " + passengerName + " to " + destination);
        System.out.println("Price: Rs. 300");
    }
}


class Train extends Transport {
    Train(String passengerName, String destination) {
        super(passengerName, destination);
    }

    @Override
    void bookTicket() {
        System.out.println("Train Ticket Booked for " + passengerName + " to " + destination);
        System.out.println("Price: Rs. 800");
    }
}


class Flight extends Transport {
    Flight(String passengerName, String destination) {
        super(passengerName, destination);
    }

    @Override
    void bookTicket() {
        System.out.println("Flight Ticket Booked for " + passengerName + " to " + destination);
        System.out.println("Price: Rs. 5000");
    }
}


public class BookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter destination: ");
        String dest = sc.nextLine();

        System.out.println("\nChoose Transport Mode:");
        System.out.println("1. Bus");
        System.out.println("2. Train");
        System.out.println("3. Flight");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        Transport t; // reference of abstract class

        switch (choice) {
            case 1:
                t = new Bus(name, dest);
                break;
            case 2:
                t = new Train(name, dest);
                break;
            case 3:
                t = new Flight(name, dest);
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.println("\n--- Booking Details ---");
        t.bookTicket(); // runtime polymorphism

        sc.close();
    }
}

