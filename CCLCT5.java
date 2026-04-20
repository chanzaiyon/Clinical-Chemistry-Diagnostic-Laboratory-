public class CCLCT5 extends ClinicalChemistryLaboratory {

    private int WBCCount;
    private int RBCCount;
    private int Hemoglobin;
    private int Hematocrit;
    private int MCV;
    private int MCH;
    private int MCHC;
    private int PlateletCount;
    private int Neutrophils;
    private int Lymphocytes;
    private double Psa;
    private double Cea;
    private double Afp;
    private double Ca125;
    private double Ca199;
    private double Hcg;
    private String BRCA1;



    public CCLCT5() {}
    public CCLCT5(String patientName, String testName, String testType, int age, String gender, String result, int numTest, int WBCCount, int RBCCount, int Hemoglobin, int Hematocrit, int MCV, int MCH, int MCHC, int PlateletCount, int Neutrophils, int Lymphocytes, int payment, double Psa, double Cea, double Afp, double Ca125, double Ca199, double Hcg, String BRCA1, double mmoValue, double mgValue) {
        super(patientName, testName, testType, age, gender, result, numTest, payment);
        this.WBCCount = WBCCount;
        this.RBCCount = RBCCount;
        this.Hemoglobin = Hemoglobin;
        this.Hematocrit = Hematocrit;
        this.MCV = MCV;
        this.MCH = MCH;
        this.MCHC = MCHC;
        this.PlateletCount = PlateletCount;
        this.Neutrophils = Neutrophils;
        this.Lymphocytes = Lymphocytes;
        this.Psa = Psa;
        this.Cea = Cea;
        this.Afp = Afp;
        this.Ca125 = Ca125;
        this.Ca199 = Ca199;
        this.Hcg = Hcg;
        this.BRCA1 = BRCA1;
    }

    public void setPsa(double Psa) {
        this.Psa = Psa;
    }
    public void setCea(double Cea) {
        this.Cea = Cea;
    }
    public void setAfp(double Afp) {
        this.Afp = Afp;
    }
    public void setCa125(double Ca125) {
        this.Ca125 = Ca125;
    }
    public void setCa199(double Ca199) {
        this.Ca199 = Ca199;
    }
    public void setHcg(double Hcg) {
        this.Hcg = Hcg;
    }
    public void setBRCA1(String BRCA1) {
        this.BRCA1 = BRCA1;
    }
    public String getBRCA1() {
        return BRCA1;
    }
    public double getPsa() {
        return Psa;
    }
    public double getCea() {
        return Cea;
    }
    public double getAfp() {
        return Afp;
    }
    public double getCa125() {
        return Ca125;
    }
    public double getCa199() {
        return Ca199;
    }
    public double getHcg() {
        return Hcg;
    }
    public int getWBCCount() {
        return WBCCount;
    }
    public int getRBCCount() {
        return RBCCount;
    }
    public int getHemoglobin() {
        return Hemoglobin;
    }
    public int getHematocrit() {
        return Hematocrit;
    }
    public int getMCV() {
        return MCV;
    }
    public int getMCH() {
        return MCH;
    }
    public int getMCHC() {
        return MCHC;
    }
    public int getPlateletCount() {
        return PlateletCount;
    }
    public int getNeutrophils() {
        return Neutrophils;
    }
    public int getLymphocytes() {
        return Lymphocytes;
    }
    public void setWBCCount(int WBCCount) {
        this.WBCCount = WBCCount;
    }
    public void setRBCCount(int RBCCount) {
        this.RBCCount = RBCCount;
    }
    public void setHemoglobin(int Hemoglobin) {
        this.Hemoglobin = Hemoglobin;
    }
    public void setHematocrit(int Hematocrit) {
        this.Hematocrit = Hematocrit;
    }
    public void setMCV(int MCV) {
        this.MCV = MCV;
    }
    public void setMCH(int MCH) {
        this.MCH = MCH;
    }
    public void setMCHC(int MCHC) {
        this.MCHC = MCHC;
    }
    public void setPlateletCount(int PlateletCount) {
        this.PlateletCount = PlateletCount;
    }
    public void setNeutrophils(int Neutrophils) {
        this.Neutrophils = Neutrophils;
    }
    public void setLymphocytes(int Lymphocytes) {
        this.Lymphocytes = Lymphocytes;
    }

    public void DisplayCompleteBloodCount() {
        System.out.println("----\nComplete Blood Count (CBC) Result----");
        System.out.println("\nWBC Count: " + WBCCount + " cells/mcL");
        System.out.println("\nRBC Count: " + RBCCount + " million cells/mcL");
        System.out.println("\nHemoglobin: " + Hemoglobin + " g/dL");
        System.out.println("\nHematocrit: " + Hematocrit + " %");
        System.out.println("\nMCV: " + MCV + " fL");
        System.out.println("\nMCH: " + MCH + " pg");
        System.out.println("\nMCHC: " + MCHC + " g/dL");
        System.out.println("\nPlatelet Count: " + PlateletCount + " cells/mcL");
        System.out.println("\nNeutrophils: " + Neutrophils + " %");
        System.out.println("\nLymphocytes: " + Lymphocytes + " %");

        System.out.println("\nInterpretation:");
        if (WBCCount < 4500) {
            System.out.println("WBC Count: " + WBCCount + " cells/mcL - Low (Leukopenia)");
        } else if (WBCCount >= 4500 && WBCCount <= 11000) {
            System.out.println("WBC Count: " + WBCCount + " cells/mcL - Normal");
        } else {
            System.out.println("WBC Count: " + WBCCount + " cells/mcL - High (Leukocytosis)");
        }

        if (RBCCount < 4.5) {
            System.out.println("RBC Count: " + RBCCount + " million cells/mcL - Low (Anemia)");
        } else if (RBCCount >= 4.5 && RBCCount <= 5.9) {
            System.out.println("RBC Count: " + RBCCount + " million cells/mcL - Normal");
        } else {
            System.out.println("RBC Count: " + RBCCount + " million cells/mcL - High (Polycythemia)");
        }

        if (Hemoglobin < 13.5) {
            System.out.println("Hemoglobin: " + Hemoglobin + " g/dL - Low (Anemia)");
        } else if (Hemoglobin >= 13.5 && Hemoglobin <= 17.5) {
            System.out.println("Hemoglobin: " + Hemoglobin + " g/dL - Normal");
        } else {
            System.out.println("Hemoglobin: " + Hemoglobin + " g/dL - High (Polycythemia)");
        }

        if (Hematocrit < 38.8) {
            System.out.println("Hematocrit: " + Hematocrit + " % - Low (Anemia)");
        } else if (Hematocrit >= 38.8 && Hematocrit <= 50) {
            System.out.println("Hematocrit: " + Hematocrit + " % - Normal");
        } else {
            System.out.println("Hematocrit: " + Hematocrit + " % - High (Polycythemia)");
        }

        if (MCV < 80) {
            System.out.println("MCV: " + MCV + " fL - Low (Microcytic)");
        } else if (MCV >= 80 && MCV <= 100) {
            System.out.println("MCV: " + MCV + " fL - Normal");
        } else {
            System.out.println("MCV: " + MCV + " fL - High (Macrocytic)");
        }

        if (MCH < 27) {
            System.out.println("MCH: " + MCH + " pg - Low (Hypochromic)");
        } else if (MCH >= 27 && MCH <= 33) {
            System.out.println("MCH: " + MCH + " pg - Normal");
        } else {
            System.out.println("MCH: " + MCH + " pg - High (Hyperchromic)");
        }

        if (MCHC < 32) {
            System.out.println("MCHC: " + MCHC + " g/dL - Low (Hypochromic)");
        } else if (MCHC >= 32 && MCHC <= 36) {
            System.out.println("MCHC: " + MCHC + " g/dL - Normal");
        } else {
            System.out.println("MCHC: " + MCHC + " g/dL - High (Hyperchromic)");
        }

        if (PlateletCount < 150000) {
            System.out.println("Platelet Count: " + PlateletCount + " cells/mcL - Low (Thrombocytopenia)");
        } else if (PlateletCount >= 150000 && PlateletCount <= 450000) {
            System.out.println("Platelet Count: " + PlateletCount + " cells/mcL - Normal");
        } else {
            System.out.println("Platelet Count: " + PlateletCount + " cells/mcL - High (Thrombocytosis)");
        }

        if (Neutrophils < 40) {
            System.out.println("Neutrophils: " + Neutrophils + " % - Low (Neutropenia)");
        } else if (Neutrophils >= 40 && Neutrophils <= 60) {
            System.out.println("Neutrophils: " + Neutrophils + " % - Normal");
        } else {
            System.out.println("Neutrophils: " + Neutrophils + " % - High (Neutrophilia)");
        }

        if (Lymphocytes < 20) {
            System.out.println("Lymphocytes: " + Lymphocytes + " % - Low (Lymphocytopenia)");
        } else if (Lymphocytes >= 20 && Lymphocytes <= 40) {
            System.out.println("Lymphocytes: " + Lymphocytes + " % - Normal");
        } else {
            System.out.println("Lymphocytes: " + Lymphocytes + " % - High (Lymphocytosis)");
        }
    }

    public void DisplayPSA() {
        System.out.println("----\nProstate-Specific Antigen (PSA) Result----");
        System.out.println("\nPSA Level: " + Psa + " ng/mL");
        double psaLevel = Psa;
        if (psaLevel < 4) {
            System.out.println("Interpretation: Normal");
        } else if (psaLevel >= 4 && psaLevel < 10) {
            System.out.println("Interpretation: Borderline - Consider further evaluation");
        } else {
            System.out.println("Interpretation: Elevated - Recommend urological consultation");
        }
    }

    public void DisplayCEA() {
        System.out.println("----\nCarcinoembryonic Antigen (CEA) Result----");
        System.out.println("\nCEA Level: " + Cea + " ng/mL");
        double ceaLevel = Cea;
        if (ceaLevel < 3) {
            System.out.println("Interpretation: Normal");
        } else if (ceaLevel >= 3 && ceaLevel < 5) {
            System.out.println("Interpretation: Borderline - Consider further evaluation");
        } else {
            System.out.println("Interpretation: Elevated - Recommend oncological consultation");
        }
    }

    public void AFP() {
        System.out.println("----\nAlpha-Fetoprotein (AFP) Result----");
        System.out.println("\nAFP Level: " + Afp + " ng/mL");
        double afpLevel = Afp;
        if (afpLevel < 10) {
            System.out.println("Interpretation: Normal");
        } else if (afpLevel >= 10 && afpLevel < 20) {
            System.out.println("Interpretation: Borderline - Consider further evaluation");
        } else {
            System.out.println("Interpretation: Elevated - Recommend oncological consultation");
        }
    }

    public void CA125() {
        System.out.println("----\nCancer Antigen 125 (CA-125) Result----");
        System.out.println("\nCA-125 Level: " + Ca125 + " U/mL");
        double ca125Level = Ca125;
        if (ca125Level < 35) {
            System.out.println("Interpretation: Normal");
        } else if (ca125Level >= 35 && ca125Level < 65) {
            System.out.println("Interpretation: Borderline - Consider further evaluation");
        } else {
            System.out.println("Interpretation: Elevated - Recommend gynecological consultation");
        }
    }

    public void CA199() {
        System.out.println("----\nCancer Antigen 19-9 (CA19-9) Result----");
        System.out.println("\nCA19-9 Level: " + Ca199 + " U/mL");
        double ca199Level = Ca199;
        if (ca199Level < 37) {
            System.out.println("Interpretation: Normal");
        } else if (ca199Level >= 37 && ca199Level < 100) {
            System.out.println("Interpretation: Borderline - Consider further evaluation");
        } else {
            System.out.println("Interpretation: Elevated - Recommend oncological consultation");
        }
    }

    public void HCG() {
        System.out.println("----\nHuman Chorionic Gonadotropin (hCG) Result----");
        System.out.println("\nhCG Level: " + Hcg + " mIU/mL");
        double hcgLevel = Hcg;
        if (hcgLevel < 5) {
            System.out.println("Interpretation: Negative for pregnancy");
        } else if (hcgLevel >= 5 && hcgLevel < 25) {
            System.out.println("Interpretation: Borderline - Consider repeat testing in 48-72 hours");
        } else {
            System.out.println("Interpretation: Positive for pregnancy");
        }
    }

    public void BRCA1() {
        System.out.println("----\nBRCA1 Gene Mutation Result----");
        System.out.println("\nBRCA1 Mutation Status: " + BRCA1);
        String mutationStatus = BRCA1;
        if (mutationStatus.equalsIgnoreCase("Negative")) {
            System.out.println("Interpretation: No BRCA1 mutation detected - standard risk");
        } else if (mutationStatus.equalsIgnoreCase("Positive")) {
            System.out.println("Interpretation: BRCA1 mutation detected - increased risk for breast and ovarian cancer");
        } else {
            System.out.println("Interpretation: Invalid result - unable to interpret");
        }
    }
}