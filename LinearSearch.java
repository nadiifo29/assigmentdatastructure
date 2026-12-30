package searching;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] ipAddresses = {
                "192.168.1.15",
                "192.168.1.10",
                "192.168.1.25",
                "192.168.1.12",
                "192.168.1.20"
        };

        System.out.print("Enter IP address: ");
        String searchIP = input.nextLine();

        boolean found = false;

        for (int i = 0; i < ipAddresses.length; i++) {

            if (ipAddresses[i].equals(searchIP)) {

                System.out.println("Device found!");
                System.out.println("IP Address: " + ipAddresses[i]);
                System.out.println("Position: " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Device not found in the network");
        }

        input.close();
    }
}
