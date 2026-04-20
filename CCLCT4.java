public class CCLCT4 extends ClinicalChemistryLaboratory {
    private int phlevel;
    private int volume;
    private String color;
    private String clarity;
    private String ordor;
    private String conclusion1;
    private String conclusion2;
    private String conclusion3;
    private String conclusion4;
    private double SG;
    private String glucose;
    private String protein;
    private String ketones;
    private String blood;
    private String bilirubin;
    private int urobilinogen;
    private String leukocyte;

    public CCLCT4() {}
    public CCLCT4(String patientName, String testName, String testType, int age, String gender, String result, String color, String clarity, String ordor, String pus, String interpretation, int numTest, int Testlevel1, int testlevel2, int Testlevel3, int Testlevel4, int phlevel, int volume, String conclusion1, String conclusion2, String conclusion3, String conclusion4, int payment, double SG, String glucose, String protein, String ketones, String blood, String bilirubin, int urobilinogen, String leukocyte, double mmoValue, double mgValue) {
        super(patientName, testName, testType, age, gender, result, numTest, payment);
        this.phlevel = phlevel;
        this.volume = volume;
        this.color = color;
        this.clarity = clarity;
        this.ordor = ordor;
        this.conclusion1 = conclusion1;
        this.conclusion2 = conclusion2;
        this.conclusion3 = conclusion3;
        this.conclusion4 = conclusion4;
        this.SG = SG;
        this.glucose = glucose;
        this.protein = protein;
        this.ketones = ketones;
        this.blood = blood;
        this.bilirubin = bilirubin;
        this.urobilinogen = urobilinogen;
        this.leukocyte = leukocyte;
    }

    public int getPhlevel() {
        return phlevel;
    }
    public String getColor() {
        return color;
    }
    public String getClarity() {
        return clarity;
    }
    public String getOrdor() {
        return ordor;
    }
    public int getVolume() {
        return volume;
    }
    public double getSG() {
        return SG;
    }
    public String getGlucose() {
        return glucose;
    }
    public String getProtein() {
        return protein;
    }
    public String getKetones() {
        return ketones;
    }
    public String getBlood() {
        return blood;
    }
    public String getBilirubin() {
        return bilirubin;
    }
    public int getUrobilinogen() {
        return urobilinogen;
    }
    public String getLeukocyte() {
        return leukocyte;
    }

    public void setSG(double SG) {
        this.SG = SG;
    }
    public void setGlucose(String glucose) {
        this.glucose = glucose;
    }
    public void setProtein(String protein) {
        this.protein = protein;
    }
    public void setKetones(String ketones) {
        this.ketones = ketones;
    }
    public void setBlood(String blood) {
        this.blood = blood;
    }
    public void setBilirubin(String bilirubin) {
        this.bilirubin = bilirubin;
    }
    public void setUrobilinogen(int urobilinogen) {
        this.urobilinogen = urobilinogen;
    }
    public void setLeukocyte(String leukocyte) {
        this.leukocyte = leukocyte;
    }
    public void setVolume(int volume) {
        this.volume = volume;
    }
    public void setPhlevel(int phlevel) {
        this.phlevel = phlevel;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setClarity(String clarity) {
        this.clarity = clarity;
    }
    public void setOrdor(String ordor) {
        this.ordor = ordor;
    }

    public void DisplayUrinalysis1() {
        if(color.equalsIgnoreCase("Pale Yellow") || color.equalsIgnoreCase("Straw") || color.equalsIgnoreCase("Light Yellow")) {
            conclusion1 = "Interpretation: Normal";
        } else if (color.equalsIgnoreCase("Yellow") || color.equalsIgnoreCase("Dark Yellow") || color.equalsIgnoreCase("Amber")) {
            conclusion1 = "Interpretation: Mildly concentrated - may indicate mild dehydration or normal variation";
        } else if (color.equalsIgnoreCase("Dark Amber") || color.equalsIgnoreCase("Honey") || color.equalsIgnoreCase("Syrup")) {
            conclusion1 = "Interpretation: Moderately concentrated - may indicate moderate dehydration or presence of bilirubin";
        } else if (color.equalsIgnoreCase("Brown") || color.equalsIgnoreCase("Tea") || color.equalsIgnoreCase("Cola")) {
            conclusion1 = "Interpretation: Highly concentrated - may indicate severe dehydration, liver disease, or presence of myoglobin";
        } else if (color.equalsIgnoreCase("Red") || color.equalsIgnoreCase("Pink") || color.equalsIgnoreCase("Red-tinged")) {
            conclusion1 = "Interpretation: Presence of blood (hematuria) - may indicate urinary tract infection, kidney stones, or trauma";
        } else if (color.equalsIgnoreCase("Oyrange") || color.equalsIgnoreCase("Bright Orange") || color.equalsIgnoreCase("Neon Orange")) {
            conclusion1 = "Interpretation: May indicate presence of certain medications (e.g., rifampin) or food dyes; can also be a sign of dehydration";
        } else if (color.equalsIgnoreCase("Green") || color.equalsIgnoreCase("Blue-Green") || color.equalsIgnoreCase("Bright Green")) {
            conclusion1 = "Interpretation: May indicate presence of certain medications (e.g., propofol) or bacterial infection with Pseudomonas species";
        } else {
            conclusion1 = "Interpretation: Unknown color - may indicate unusual substances in urine";
        }
        if(clarity.equalsIgnoreCase("Clear") || clarity.equalsIgnoreCase("Transparent")) {
            conclusion2 = "Interpretation: Normal";
        } else if (clarity.equalsIgnoreCase("Slightly Cloudy") || clarity.equalsIgnoreCase("Hazy")) {
            conclusion2 = "Interpretation: May indicate presence of mucus, epithelial cells, or mild infection";
        } else if (clarity.equalsIgnoreCase("Cloudy") || clarity.equalsIgnoreCase("Turbid")) {
            conclusion2 = "Interpretation: May indicate presence of bacteria, white blood cells, or significant infection";
        } else if (clarity.equalsIgnoreCase("Milky") || clarity.equalsIgnoreCase("Opaque")) {
            conclusion2 = "Interpretation: May indicate presence of chyle (lymphatic fluid) or severe infection";
        } else {
            conclusion2 = "Interpretation: Unknown clarity - may indicate unusual substances in urine";
        }
        if (ordor.equalsIgnoreCase("None") || ordor.equalsIgnoreCase("Faint") || ordor.equalsIgnoreCase("Mild")) {
            conclusion3 = "Interpretation: Normal";
        } else if (ordor.equalsIgnoreCase("Strong") || ordor.equalsIgnoreCase("Pungent")) {
            conclusion3 = "Interpretation: May indicate presence of certain foods (e.g., asparagus), dehydration, or infection";
        } else if (ordor.equalsIgnoreCase("Sweet") || ordor.equalsIgnoreCase("Fruity")) {
            conclusion3 = "Interpretation: May indicate presence of ketones - can be a sign of diabetic ketoacidosis or starvation";
        } else if (ordor.equalsIgnoreCase("Ammonia-like") || ordor.equalsIgnoreCase("Foul")) {
            conclusion3 = "Interpretation: May indicate presence of bacteria producing ammonia - can be a sign of urinary tract infection";
        } else {
            conclusion3 = "Interpretation: Unknown odor - may indicate unusual substances in urine";
        }

        if (volume < 500) {
            conclusion4 = "Interpretation: Low urine output (oliguria) - may indicate dehydration, kidney dysfunction, or urinary obstruction";
        } else if (volume >= 500 && volume <= 2000) {
            conclusion4 = "Interpretation: Normal urine output";
        } else if (volume > 2000) {
            conclusion4 = "Interpretation: High urine output (polyuria) - may indicate diabetes mellitus, diabetes insipidus, or excessive fluid intake";
        } else {
            conclusion4 = "Interpretation: Unknown volume - may indicate measurement error or unusual circumstances";
        }
        System.out.println("----\nUrinalysis Result----");
        System.out.println("----- MACROSCOPIC EXAMINATION -----");
        System.out.println("\nColor: " + color);
        System.out.println("Interpretation: " + conclusion1);

        System.out.println("\nClarity: " + clarity);
        System.out.println("Interpretation: " + conclusion2);

        System.out.println("\nOrdor: " + ordor);
        System.out.println("Interpretation: " + conclusion3);

        System.out.println("\nVolume: " + volume + " mL");
        System.out.println("Interpretation: " + conclusion4);
    }

    public void DisplayUrinalysis2() {
        String interpretation = "";
        if (phlevel < 5) {
            interpretation = "Acidic urine - may indicate high protein diet, diabetes, or diarrhea";
        } else if (phlevel >= 5 && phlevel <= 7) {
            interpretation = "Normal urine pH";
        } else if (phlevel > 7) {
            interpretation = "Alkaline urine - may indicate urinary tract infection, kidney stones, or vegetarian diet";
        } else {
            interpretation = "Unknown pH level - may indicate measurement error or unusual circumstances";
        }

        double SG = 0;
        String SGInterpretation;
        if (SG < 1.005) {
            SGInterpretation = "Low specific gravity - may indicate overhydration or diabetes insipidus";
        } else if (SG >= 1.005 && SG <= 1.030) {
            SGInterpretation = "Normal specific gravity";
        } else if (SG > 1.030) {
            SGInterpretation = "High specific gravity - may indicate dehydration, kidney dysfunction, or presence of glucose/protein in urine";
        } else {
            SGInterpretation = "Unknown specific gravity - may indicate measurement error or unusual circumstances";
        }
        
        String glucose = "";
        String glucoseInterpretation;
        if (glucose.equalsIgnoreCase("Negative") || glucose.equalsIgnoreCase("None")) {
            glucoseInterpretation = "Interpretation: Normal - no glucose detected in urine";
        } else if (glucose.equalsIgnoreCase("Trace") || glucose.equalsIgnoreCase("Small")) {
            glucoseInterpretation = "Interpretation: Mild glucosuria - may indicate early diabetes or stress-induced hyperglycemia";
        } else if (glucose.equalsIgnoreCase("Moderate") || glucose.equalsIgnoreCase("Large")) {
            glucoseInterpretation = "Interpretation: Significant glucosuria - may indicate uncontrolled diabetes mellitus or renal glucosuria";
        } else {
            glucoseInterpretation = "Interpretation: Unknown glucose result - may indicate measurement error or unusual circumstances";
        }
        String protein = "";
        String proteinInterpretation = "";
        if (protein.equalsIgnoreCase("Negative") || protein.equalsIgnoreCase("None")) {
            proteinInterpretation = "Interpretation: Normal - no protein detected in urine";
        } else if (protein.equalsIgnoreCase("Trace") || protein.equalsIgnoreCase("Small")) {
            proteinInterpretation = "Interpretation: Mild proteinuria - may indicate early kidney disease, exercise-induced proteinuria, or fever";
        } else if (protein.equalsIgnoreCase("Moderate") || protein.equalsIgnoreCase("Large")) {
            proteinInterpretation = "Interpretation: Significant proteinuria - may indicate nephrotic syndrome, glomerulonephritis, or severe kidney damage";
        } else {
            proteinInterpretation = "Interpretation: Unknown protein result - may indicate measurement error or unusual circumstances";
        }

        String ketones = "";
        String ketonesInterpretation = "";
        if (ketones.equalsIgnoreCase("Negative") || ketones.equalsIgnoreCase("None")) {
            ketonesInterpretation = "Interpretation: Normal - no ketones detected in urine";
        } else if (ketones.equalsIgnoreCase("Trace") || ketones.equalsIgnoreCase("Small")) {
            ketonesInterpretation = "Interpretation: Mild ketonuria - may indicate fasting, low-carbohydrate diet, or early diabetic ketoacidosis";
        } else if (ketones.equalsIgnoreCase("Moderate") || ketones.equalsIgnoreCase("Large")) {
            ketonesInterpretation = "Interpretation: Significant ketonuria - may indicate uncontrolled diabetes mellitus, diabetic ketoacidosis, or starvation";
        } else {
            ketonesInterpretation = "Interpretation: Unknown ketone result - may indicate measurement error or unusual circumstances";
        }

        String blood = "";
        String bloodInterpretation = "";
        if (blood.equalsIgnoreCase("Negative") || blood.equalsIgnoreCase("None")) {
            bloodInterpretation = "Interpretation: Normal - no blood detected in urine";
        } else if (blood.equalsIgnoreCase("Trace") || blood.equalsIgnoreCase("Small")) {
            bloodInterpretation = "Interpretation: Mild hematuria - may indicate urinary tract infection, kidney stones, or mild trauma";
        } else if (blood.equalsIgnoreCase("Moderate") || blood.equalsIgnoreCase("Large")) {
            bloodInterpretation = "Interpretation: Significant hematuria - may indicate severe urinary tract infection, kidney stones, trauma, or malignancy";
        } else {
            bloodInterpretation = "Interpretation: Unknown blood result - may indicate measurement error or unusual circumstances";
        }

        String bilirubin = "";
        String bilirubinInterpretation = "";
        if (bilirubin.equalsIgnoreCase("Negative") || bilirubin.equalsIgnoreCase("None")) {
            bilirubinInterpretation = "Interpretation: Normal - no bilirubin detected in urine";
        } else if (bilirubin.equalsIgnoreCase("Trace") || bilirubin.equalsIgnoreCase("Small")) {
            bilirubinInterpretation = "Interpretation: Mild bilirubinuria - may indicate early liver disease or hemolysis";
        } else if (bilirubin.equalsIgnoreCase("Moderate") || bilirubin.equalsIgnoreCase("Large")) {
            bilirubinInterpretation = "Interpretation: Significant bilirubinuria - may indicate severe liver disease, biliary obstruction, or hemolysis";
        } else {
            bilirubinInterpretation = "Interpretation: Unknown bilirubin result - may indicate measurement error or unusual circumstances";
        }

        int urobilinogen = 0;
        String urobilinogenInterpretation = "";
        if (urobilinogen < 0.2) {
            urobilinogenInterpretation = "Interpretation: Low urobilinogen - may indicate biliary obstruction or antibiotic use";
        } else if (urobilinogen >= 0.2 && urobilinogen <= 1.0) {
            urobilinogenInterpretation = "Interpretation: Normal urobilinogen levels";
        } else if (urobilinogen > 1.0) {
            urobilinogenInterpretation = "Interpretation: High urobilinogen - may indicate liver disease, hemolysis, or increased bilirubin production";
        } else {
            urobilinogenInterpretation = "Interpretation: Unknown urobilinogen result - may indicate measurement error or unusual circumstances";
        }

        String leukocyte = "";
        String leukocyteInterpretation = "";
        if (leukocyte.equalsIgnoreCase("Negative") || leukocyte.equalsIgnoreCase("None")) {
            leukocyteInterpretation = "Interpretation: Normal - no leukocytes detected in urine";
        } else if (leukocyte.equalsIgnoreCase("Trace") || leukocyte.equalsIgnoreCase("Small")) {
            leukocyteInterpretation = "Interpretation: Mild pyuria - may indicate early urinary tract infection or inflammation";
        } else if (leukocyte.equalsIgnoreCase("Moderate") || leukocyte.equalsIgnoreCase("Large")) {
            leukocyteInterpretation = "Interpretation: Significant pyuria - may indicate urinary tract infection, pyelonephritis, or severe inflammation";
        } else {
            leukocyteInterpretation = "Interpretation: Unknown leukocyte result - may indicate measurement error or unusual circumstances";
        }
        System.out.println("----\nUrinalysis Result----");
        System.out.println("----- CHEMICAL EXAMINATION -----");
        System.out.println("\nUrine pH Level: " + phlevel);
        System.out.println(interpretation);
        System.out.println("\nSpecific Gravity: " + SG);
        System.out.println("Interpretation: " + SGInterpretation);
        System.out.println("\nGlucose: " + glucoseInterpretation);
        System.out.println("\nProtein: " + proteinInterpretation);
        System.out.println("\nKetones: " + ketonesInterpretation);
        System.out.println("\nBlood: " + bloodInterpretation);
        System.out.println("\nBilirubin: " + bilirubinInterpretation);
        System.out.println("\nUrobilinogen: " + urobilinogenInterpretation);
        System.out.println("\nLeukocytes: " + leukocyteInterpretation);
    }
}