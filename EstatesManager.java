import java.util.Scanner;

public class EstatesManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccommodationArea gym = new GymArea();
        AccommodationArea swimming = new SwimmingArea();
        AccommodationArea activeArea = gym;

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("S - Select active area (G = Gym, P = Swimming)");
            System.out.println("W - Add occupants");
            System.out.println("X - Remove occupants");
            System.out.println("Y - Switch ON a light (1-3)");
            System.out.println("Z - Switch OFF a light (1-3)");
            System.out.println("R - Report status");
            System.out.println("Q - Quit program");
            System.out.print("Enter option: ");
            String option = sc.nextLine().trim().toUpperCase();

            switch (option) {
                case "S":
                    activeArea = selectArea(sc, gym, swimming);
                    break;
                case "W":
                    int addN = promptInt(sc, "Enter number of occupants to add: ");
                    activeArea.addOccupants(addN);
                    System.out.println(addN + " occupants added to " + activeArea.getAreaName());
                    break;
                case "X":
                    int remN = promptInt(sc, "Enter number of occupants to remove: ");
                    if (remN > activeArea.getOccupants()) {
                        System.out.println("Cannot remove more occupants than present!");
                    } else {
                        activeArea.removeOccupants(remN);
                        System.out.println(remN + " occupants removed from " + activeArea.getAreaName());
                    }
                    break;
                case "Y":
                    int lightOn = promptLight(sc, "Enter light number to switch ON (1-3): ");
                    if (activeArea.switchLightOn(lightOn))
                        System.out.println("Light " + lightOn + " switched ON in " + activeArea.getAreaName());
                    break;
                case "Z":
                    int lightOff = promptLight(sc, "Enter light number to switch OFF (1-3): ");
                    if (activeArea.switchLightOff(lightOff))
                        System.out.println("Light " + lightOff + " switched OFF in " + activeArea.getAreaName());
                    break;
                case "R":
                    System.out.println("--- STATUS REPORT ---");
                    System.out.println(activeArea.reportStatus());
                    break;
                case "Q":
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    // Helper for selecting area
    private static AccommodationArea selectArea(Scanner sc, AccommodationArea gym, AccommodationArea swimming) {
        while (true) {
            System.out.print("Select area (G = Gym, P = Swimming): ");
            String sel = sc.nextLine().trim().toUpperCase();
            if (sel.equals("G")) return gym;
            else if (sel.equals("P")) return swimming;
            else System.out.println("Invalid area! Try again.");
        }
    }

    // Helper for integer input with validation
    private static int promptInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(input);
                if (n >= 0) return n;
                System.out.println("Please enter a non-negative integer!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer.");
            }
        }
    }

    // Helper for light input validation
    private static int promptLight(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(input);
                if (n >= 1 && n <= 3) return n;
                System.out.println("Light number must be 1, 2, or 3.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer 1-3.");
            }
        }
    }
}