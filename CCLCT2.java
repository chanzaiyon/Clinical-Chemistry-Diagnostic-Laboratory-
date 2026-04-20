public class CCLCT2 extends ClinicalChemistryLaboratory {
    private String color;
    private String pus;
    private String interpretation;
    private String Texture;
    private String StoolColor;
    private String Indicator1;
    private String Indicator2;
    private int parasite;
    private int puslevel;
    private int bloodcells;
    private int ApproxHb;
    private String Result;
    private String cliAct;
    

    public CCLCT2() {}
    public CCLCT2(String patientName, String testName, String testType, int age, String gender, String result, String color, String pus, String interpretation, int numTest, String Texture, String StoolColor, int parasite, int puslevel, int bloodcells, String cliAct, String Result, int ApproxHb, int payment, double mmoValue, double mgValue) {
        super(patientName, testName, testType, age, gender, result, numTest, payment);
        this.color = color;
        this.pus = pus;
        this.interpretation = interpretation;
        this.Texture = Texture;
        this.StoolColor = StoolColor;
        this.parasite = parasite;
        this.puslevel = puslevel;
        this.bloodcells = bloodcells;
        this.ApproxHb =  ApproxHb;
        this.Result = Result;
        this.cliAct = cliAct;
    }

    public int getApproxHb(){
        return ApproxHb;
    }
    public String getResult(){
        return Result;
    }
    public int getparasite() {
        return parasite;
    }
    public int getpuslevel() {
        return puslevel;
    }
    public int getbloodcells() {
        return bloodcells;
    }

    public String getTexture() {
        return Texture;
    }
    
    public String getStoolColor() {
        return StoolColor;
    }
    public String getColor() {
        return color;
    }
    public String getPus() {
        return pus;
    }
    public void setTexture(String Texture) {
        this.Texture = Texture;
    }
    public String getInterpretation() {
        return interpretation;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setStoolColor(String StoolColor){
        this.StoolColor = StoolColor;
    }
    public void setPus(String pus) { 
        this.pus = pus;
    }
    public void setInterpretation(String interpretation) {
        this.interpretation = interpretation;
    }
    public void setparasite(int parasite) {
        this.parasite = parasite;
    }
    public void setpuslevel(int puslevel) {
        this.puslevel = puslevel;
    }
    public void setbloodcells(int bloodcells) {
        this.bloodcells = bloodcells;
    }

    public void setApproxHb(int ApproxHb){
        this.ApproxHb = ApproxHb;
    }
    public void setResult(String Result){
        this.Result = Result;
    }
    public void setcliAct(String cliAct){
        this.cliAct = cliAct;
    }

    public void ShowStoolTest() {
        if (color.equalsIgnoreCase("brown") && pus.equalsIgnoreCase("negative")) {
            interpretation = "Normal";
        } else if (color.equalsIgnoreCase("black") && pus.equalsIgnoreCase("positive")) {
            interpretation = "Infection or bleeding";
        } else if (color.equalsIgnoreCase("yellow") && pus.equalsIgnoreCase("positive")) {
            interpretation = "Infection or malabsorption";
        } else {
            interpretation = "Abnormal result, further investigation needed";
        }
        if (Texture.equalsIgnoreCase("Watery")) {
            System.out.println("Severe Diarrhea");
        } else if (Texture.equalsIgnoreCase("Loose")) {
            System.out.println("Mild Diarrhea");
        } else if (Texture.equalsIgnoreCase("Soft")) {
            System.out.println("Borderline Normal");
        } else if (Texture.equalsIgnoreCase("Formed")) {
            System.out.println("Normal");
        } else if (Texture.equalsIgnoreCase("Hard")) {
            System.out.println("Constipation");
        }

        if (bloodcells <= 2) {
            Indicator1 = "Normal";
        } else {
            Indicator1 = "Abnormal";
        }
        if (parasite <= 0) {
            Indicator2 = "Normal";
        } else {
            Indicator2 = "Abnormal";
        }
        System.out.println("------------- \nFecalysis ---------------");
        System.out.println("\nStool Color: " + color);
        System.out.println("\nStool Texture: " + Texture);
        System.out.println("\nPus Cells: " + pus);
        System.out.println("Interpretation: " + interpretation);
        System.out.println("\nBlood Cells: " + bloodcells);
        System.out.println("Interpretation: " + Indicator1);
        System.out.println("\nParasites: " + parasite);
        System.out.println("Interpretation: " + Indicator2);
        System.out.println("---------------------------------------");
    }

    public void Fobt() {
        if (ApproxHb < 2) {
            Result = "Clearly Negative - No Detectable Blood Found";
        } else if (ApproxHb <= 2 || ApproxHb <= 4){
            Result = "Negative - trace Within Normal";
            cliAct = "Routine follow-up";
        } else if (ApproxHb < 4 || ApproxHb <=6){
            Result = "Low Normal - minimal likely non-pathological";
            cliAct = "Monitor; repeat if symptomatic";
        } else if (ApproxHb < 6 || ApproxHb <=8){
            Result = "Borderline - approaching threshold";
            cliAct = "Repeat test; assess for dietary/medication cause";
        } else if (ApproxHb < 8 || ApproxHb <=10 ){
            Result = " Borderline positive - at cutoff threshold";
            cliAct = "Clinical correlation needed; consider colonoscopy";
        } else if (ApproxHb < 10 || ApproxHb <=15) {
            Result = "Weakly Positive - mild occult threshold";
            cliAct = "Colonoscopy recommended";
        } else if (ApproxHb < 15 || ApproxHb <=25){
            Result = "Positive - moderate occult bleeding";
            cliAct = "Colonoscopy indicated";
        } else if (ApproxHb < 25 || ApproxHb <=50){
            Result = "Moderately high Positive - significant bleeding";
            cliAct = "Urgent colonoscopy";
        } else if (ApproxHb < 50 || ApproxHb <=100) {
            Result = "High positive - active GI bleeding likely";
            cliAct = "Urgent workup; possible IBD, polyps, malignancy";
        } else if (ApproxHb < 100) {
            Result = "Strongly positive - heavy occult/frank bleeding ";
            cliAct = "Immediate GI referral and colonoscopy";
        }
        System.out.println("----- \nFOBT RESULT ----");
        System.out.println("FIT (Fecal Immunochemical test)");
        System.out.println("\nApprox HB: " + ApproxHb);
        System.out.println("\nInterpretation: " + Result);
        System.out.println("\nClinical Action: " + cliAct);
    }

}


