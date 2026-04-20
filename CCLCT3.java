public class CCLCT3 extends ClinicalChemistryLaboratory {
    // Incomplete code, logic, and the methods to be implemeted. 
    // Drug Test
    private int Testlevel1; 
    private int Testlevel2;
    private int Testlevel3;
    private int Testlevel4;
    public CCLCT3(){}
    public CCLCT3(String patientName, String testName, String testType, int age, String gender, String result, String color, String pus, String interpretation, int numTest, int Testlevel1, int Testlevel2, int Testlevel3, int Testlevel4, int payment, double mmoValue, double mgValue) {
        super(patientName, testName, testType, age, gender, result, numTest, payment);
        this.Testlevel1 = Testlevel1;
        this.Testlevel2 = Testlevel2;
        this.Testlevel3 = Testlevel3;
        this.Testlevel4 = Testlevel4;
    }

    public void setTestLevel1(int Testlevel1) {
        this.Testlevel1 = Testlevel1;
    }
    public int getTestLevel1() {
        return Testlevel1;
    }

    public void setTestLevel2(int Testlevel2) {
        this.Testlevel2 = Testlevel2;
    }

    public int getTestLevel2() {
        return Testlevel2;
    }

    public void setTestLevel3(int Testlevel3) {
        this.Testlevel3 = Testlevel3;
    }

    public int getTestLevel3() {
        return Testlevel3;
    }

    public void setTestLevel4(int Testlevel4) {
        this.Testlevel4 = Testlevel4;
    }

    public int getTestLevel4() {
        return Testlevel4;
    }

    public void DisplayMarijuanaTest() {
        System.out.println("----\nDrug Test Result----");
        System.out.println("\nMarijuana Threshold: (>=40) | Entered Range: " +  Testlevel1);
        if (Testlevel1 >= 40) {
            System.out.println("Positive: : Needs Attention and further examining");
        } else {
            System.out.println("Negative");
        }
        System.out.println("----------------------------");
    }

    public void DisplayCocaineTest() {
        System.out.println("----\nDrug Test Result----");
        System.out.println("\nCocaine Threshold: (>=20) | Entered Range: " +  Testlevel2);
        if (Testlevel2 >= 20) {
            System.out.println("Positive: Needs Attention and further examining");
        } else {
            System.out.println("Negative");
        }
        System.out.println("----------------------------");
    }

    public void DisplayOpioidTest() {
        System.out.println("----\nDrug Test Result----");
        System.out.println("\nOpioid Threshold: (<=25) | Entered Range: " +  Testlevel3);
        if (Testlevel3 >= 25) {
            System.out.println("Positive: Needs Attention and further examining");
        } else {
            System.out.println("Negative");
        }
        System.out.println("----------------------------");
    }

    public void DisplayAlchoholTest() {
        System.out.println("----\nDrug Test Result----");
        System.out.println("\nAlchohol Threshold: (<=40) | Entered Range: " +  Testlevel4);
        if (Testlevel4 >= 40) {
            System.out.println("Positive: Needs Attention and further examining");
        } else {
            System.out.println("Negative");
        }
        System.out.println("----------------------------");
    }


}