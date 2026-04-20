public class CCLCT1 extends ClinicalChemistryLaboratory {
    private double mmoValue;
    private double mgValue;

    public CCLCT1() {}

    public CCLCT1(String patientName, String testName, String testType, int age, String gender, String result, double  mmoValue, double mgValue, int numTest, int payment) {
        super(patientName, testType, testName, age, gender, result, numTest, payment);
        this.mmoValue = mmoValue;
        this.mgValue = mgValue;
    }

    public double getMmoValue() {
        return mmoValue;
    }
    public double getMgValue() {
        return mgValue;
    }

    public void setMmoValue(double mmoValue) {
        this.mmoValue = mmoValue;
    }
    public void setMgValue(double mgValue) {
        this.mgValue = mgValue;
    }
    public void setGender(String gender) {
        super.setGender(gender);
    }
    public String getGender() {
        return super.getGender();
    }

    public void ShowFBS() {
        double result = mmoValue * 18;
        String interpretation = "";
        if (result < 100.0) {
            interpretation = "Normal";
        } else if (result < 126.0) {
            interpretation = "Prediabetes";
        } else {
            interpretation = "Diabetes";
        }
        System.out.println("------- \nFASTING BLOOD SUGAR (FBS) -------");
        System.out.println("\nFasting Blood Sugar Result: " + result + " mg/dL");
        System.out.println("\nInterpretation: " + interpretation);
        System.out.println("\nRange: Normal: <100 mg/dL, Prediabetes: 100-125 mg/dL, Diabetes: >=126 mg/dL");
    }

    public void ShowRBS() {
        double result = mmoValue * 18;
        String interpretation = "";
        if (result < 140.0) {
            interpretation = "Normal";
        } else if (result < 200.0) {
            interpretation = "Prediabetes";
        } else {
            interpretation = "Diabetes";
        }
        System.out.println("\n------- \nRANDOM BLOOD SUGAR (RBS) -------");
        System.out.println("\nRandom Blood Sugar Result: " + result + " mg/dL");
        System.out.println("\nInterpretation: " + interpretation);
        System.out.println("\nRange: Normal: <140 mg/dL, Prediabetes: 140-199 mg/dL, Diabetes: >=200 mg/dL");

    }

    public void ShowCholesterol() {
        double result = mmoValue * 38.67;
        String interpretation = "";
        if (result < 200) {
            interpretation = "Desirable";
        } else if (result >= 200 && result < 240) {
            interpretation = "Borderline High"; 
        } else {
            interpretation = "High";
        }
        System.out.println("Cholesterol Result: " + result + " mg/dL");
        System.out.println("Interpretation: " + interpretation);
        System.out.println("Range: Desirable: <200 mg/dL, Borderline High: 200-239 mg/dL, High: >=240 mg/dL");
    }

    public void ShowHDL() {
        String gender = getGender();
        if(gender == null || gender.trim().isEmpty()) {
            System.out.println("ERROR: Gender is not specified. Cannot interpret HDL results.");
            return;
        }
        gender = gender.trim();
        double result = mmoValue * 38.67;
        String interpretation = "";
        if (gender.equalsIgnoreCase("Male")) {
            if (result < 40) {
                interpretation = "Low";
            } else if (result >= 40 && result < 60) {
                interpretation = "Normal";
            } else {
                interpretation = "High";
            }
        } else if (gender.equalsIgnoreCase("Female")) {
            if (result < 50) {
                interpretation = "Low";
            } else if (result >= 50 && result < 60) {
                interpretation = "Normal";
            } else {
                interpretation = "High";
            }
        } else {
            System.out.println("ERROR: Invalid gender specified. Cannot interpret HDL results.");
            return;
        }
        System.out.println("\nGender: " + gender);
        System.out.println("\nHDL Cholesterol Result: " + result + " mg/dL");
        System.out.println("\nInterpretation: " + interpretation);
        System.out.println("\nRange for Males: Low: <40 mg/dL, Normal: 40-59 mg/dL, High: >=60 mg/dL");
        System.out.println("\nRange for Females: Low: <50 mg/dL, Normal: 50-59 mg/dL, High: >=60 mg/dL");

    }
}