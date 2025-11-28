import java.util.Scanner;

// Abstract class
abstract class SmartDevice {
    abstract void turnOn();
    abstract void turnOff();
}

// Smart AC
class SmartAc extends SmartDevice {
    public void turnOn() {
        System.out.println("AC: It is very cool.");
    }
    public void turnOff() {
        System.out.println("AC: It is turned off.");
    }
}

// Smart TV
class SmartTv extends SmartDevice {
    public void turnOn() {
        System.out.println("TV: Display is ON.");
    }
    public void turnOff() {
        System.out.println("TV: It is turned off.");
    }
}

// Smart Fan
class SmartFan extends SmartDevice {
    public void turnOn() {
        System.out.println("Fan: It rotates.");
    }
    public void turnOff() {
        System.out.println("Fan: It stops rotating.");
    }
}

// Main class
public class Smarthome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose device to control:");
        System.out.println("1. Fan");
        System.out.println("2. AC");
        System.out.println("3. TV");
        int choice = sc.nextInt();

        SmartDevice device = null;

        switch (choice) {
            case 1:
                device = new SmartFan();
                break;
            case 2:
                device = new SmartAc();
                break;
            case 3:
                device = new SmartTv();
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }

        if (device != null) {
            device.turnOn();
            device.turnOff();
        }

        sc.close();
    }
}
