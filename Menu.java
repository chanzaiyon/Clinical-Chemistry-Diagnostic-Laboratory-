import java.util.Scanner;

public class Menu {
    public static int selectMainOption(Scanner scanner) {
        System.out.println("\n===== Welcome Clinical Chemistry Laboratory  =====");
        System.out.println("1. Start Test");
        System.out.println("2. Patient History");
        System.out.print("Select An Option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

    public static int selectTestType(Scanner scanner) {
        System.out.println("\nSELECT TEST TYPE ");
        System.out.println(" 1. BLOOD TESTS ");
        System.out.println(" 2. STOOL TESTS ");
        System.out.println(" 3. DRUG TESTS ");
        System.out.println(" 4. URINALYSIS ");
        System.out.println(" 5. Cancer Test");
        System.out.print(" (1-5 ): ");
        int testSelect = scanner.nextInt();
        scanner.nextLine();
        return testSelect;
    }

    public static int selectBloodTest(Scanner scanner) {
        System.out.println("\n------- BLOOD TEST -------");
        System.out.println("1. Fasting Blood Sugar (FBS)");
        System.out.println("2. Random Blood Sugar (RBS)");
        System.out.println("3. Cholesterol");
        System.out.println("4. HDL Cholesterol ");
        System.out.println("");
        System.out.print(" (1-4): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public static int selectStoolTest(Scanner scanner) {
        System.out.println("\n------- STOOL TEST -------");
        System.out.println("1. Microscopic Examination");
        System.out.println("2. Fecal Occult Blood Test ");
        System.out.println("");
        System.out.print(" (1-2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public static int selectDrugTest(Scanner scanner) {
        System.out.println("\n------- DRUG TEST -------");
        System.out.println("1. Marijuana ");
        System.out.println("2. Cocaine ");
        System.out.println("3. Opioids ");
        System.out.println("4. Alcohol ");
        System.out.print(" Select (1-4): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public static int selectUrinalysisTest(Scanner scanner) {
        System.out.println("\n------- URINALYSIS -------");
        System.out.println("1. Macroscopic Examination");
        System.out.println("2. Chemical Examination");
        System.out.print("(1-2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }

    public static int selectCancerTest(Scanner scanner){
        System.out.println("\n------- CANCER TEST -------");
        System.out.println("1. CBC - Complete Blood Count");
        System.out.println("2. Prostate-Specific Antigen (PSA) Test");
        System.out.println("3. Carcinoembryonic Antigen (CEA) Test");
        System.out.println("4. Alpha-Fetoprotein (AFP) Test");
        System.out.println("5. Cancer Antigen 125 (CA-125) Test");
        System.out.print("(1-5): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }
}
