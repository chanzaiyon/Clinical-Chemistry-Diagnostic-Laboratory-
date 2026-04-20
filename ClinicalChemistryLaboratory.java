import java.util.ArrayList;

public class ClinicalChemistryLaboratory {
    private String PatientName;
    private String TestName;
    private String TestType;
    private int age;
    private String gender;
    private int numTest;
    private String result; 
    private int payment;

    ArrayList<Integer> NumOfTest = new ArrayList<>();
    ArrayList<String> Patient = new ArrayList<>();
    ArrayList<String> Test = new ArrayList<>();
    ArrayList<Integer> Age = new ArrayList<>();
    ArrayList<String> NameofTests = new ArrayList<>();
    ArrayList<Integer> Payment = new ArrayList<>();

    public void addPatient(String patientName, String gender) {
        String safeName = (patientName == null || patientName.trim().isEmpty()) ? "Not specified" : patientName;
        String safeGender = (gender == null || gender.trim().isEmpty()) ? "Not specified" : gender;
        Patient.add("Patient Name: " + safeName);
        Patient.add("Sex: " + safeGender);
    }

    public void addNameOfTest(String TestName) {
        String safeTestName = (TestName == null || TestName.trim().isEmpty()) ? "Not specified" : TestName;
        NameofTests.add(safeTestName);
    }

    public void addTest(String TestType) { 
        String safeTestType = (TestType == null || TestType.trim().isEmpty()) ? "Not specified" : TestType; 
        Test.add(safeTestType);  
    }
    public void addAge(int age) {
        int safeAge = (age < 0) ? -1 : age;
        Age.add(safeAge);
    }

    public void addNumOfTest(int NumTest) {
        int safeNumTest = (NumTest <0) ? -1 : NumTest;
        NumOfTest.add(safeNumTest);
    }

    public ArrayList<String> getPatient() {
        return Patient;
    }
    public ArrayList<String> getTest() {
        return Test;
    }
    public ArrayList<Integer> getage() {
        return Age;
    }
    public ArrayList<Integer> getNumOfTests() {
        return NumOfTest;
    }
    public ArrayList<Integer> getPayment() {
        return Payment;
    }
    public void addPayment(int payment) {
        int safePayment = (payment < 0) ? - 1 : payment;
        Payment.add(safePayment);
    }

    public ClinicalChemistryLaboratory() {}

    public ClinicalChemistryLaboratory(String patientName, String testName, String testType, int age, String gender, String result, int numTest, int payment) {
        PatientName = patientName;
        TestName = testName;
        TestType = testType;
        this.age = age;
        this.gender = gender;
        this.result = result;
        this.numTest = numTest;
        this.payment = payment;
    }

    public String getPatientName() {
        return PatientName;
    }
    public String getTestName() {
        return TestName;
    }
    public String getTestType() {
        return TestType;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public String getResult() {
        return result;
    }

    public int getnumTest() {
        return numTest;
    }
    public void setnumTest(int numTest) {
        this.numTest = numTest;
    }

    public void setPatientName(String patientName) {
        PatientName = patientName;
    }
    public void setTestName(String testName) {
        TestName = testName;
    }
    public void setTestType(String testType) {
        TestType = testType;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setResult(String result) {
        this.result = result;
    }

    public void showResult() {
        System.out.println("\n------- CLINICAL CHEMISTRY LABORATORY RESULT -------");
        String safePatientName = (PatientName == null || PatientName.trim().isEmpty()) ? "Not specified" : PatientName;
        String safeGender = (gender == null || gender.trim().isEmpty()) ? "Not specified" : gender;
        System.out.println("Patient Name: " + safePatientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + safeGender);
        System.out.println("Number of Tests: " + numTest);
        System.out.println("Recorded Payment: " + payment + " PHP");
        showItemizedTests();
    }

    public void showItemizedTests() {
        if (NameofTests.isEmpty() || Payment.isEmpty()) {
            System.out.println("No itemized test prices available.");
            return;
        }
        System.out.println("\n------- ITEMIZED TEST PRICES -------");
        int total = 0;
        for (int i = 0; i < NameofTests.size() && i < Payment.size(); i++) {
            String testName = NameofTests.get(i);
            int price = Payment.get(i);
            System.out.println((i + 1) + ". " + testName + " - " + price + " PHP");
            total += price;
        }
        System.out.println("Total Payment: " + total + " PHP");
    }

    public void showHistory() {
        System.out.println("---------------------------------");
        System.out.println("\nRECORDED TESTS");
        System.out.println("---------------------------------");
        System.out.println("Tests Taken: " + getnumTest());
        if (Patient.isEmpty() && Test.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        for (String patient : Patient) {
            System.out.println(patient);
        }
        for (Integer age : Age) {
            System.out.println("Age: " + age);
        }
        for (String test : Test) {
            System.out.println("Type: " + test);
        }
        for (String testname: NameofTests)
            System.out.println("Specific tests: " + testname);
        System.out.println("---------------------------------");
    }
}






