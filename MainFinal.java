import java.util.Scanner;
public class MainFinal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClinicalChemistryLaboratory cclc = new ClinicalChemistryLaboratory();
        CCLCT1 c1 = new CCLCT1();
        CCLCT2 c2 = new CCLCT2();
        CCLCT3 c3 = new CCLCT3();
        CCLCT4 c4 = new CCLCT4();
        CCLCT5 c5 = new CCLCT5();
        boolean isRunning = true;

        while (isRunning) {
            int option = Menu.selectMainOption(scanner);

            if (option == 1) {
                // The user will be prompted to how many tests does the patient need to undergo.
                System.out.println("\nENTER NUMBER OF TESTS");
                System.out.print("\nEnter number of tests (1-5): ");
                cclc.setnumTest(scanner.nextInt());
                scanner.nextLine();
                System.out.println("\nPATIENT INFORMATION");
                System.out.print("\nName (First Middle Initial Last): ");
                cclc.setPatientName(scanner.nextLine());
                System.out.print("\nAge (years): ");
                cclc.setAge(scanner.nextInt());
                scanner.nextLine();
                System.out.print("\nSex (Male/Female/Other): ");
                cclc.setGender(scanner.nextLine());
                cclc.addPatient(cclc.getPatientName(), cclc.getGender());
                c1.setGender(cclc.getGender());
                cclc.addAge(cclc.getAge());
                // Return the number of tests that the patient will undergo and the patient's information.
                // iteration of the # of tests that will be conducted 
                for (int i = 0; i < cclc.getnumTest(); i++) {
                    int TestSelect = Menu.selectTestType(scanner);

                    if (TestSelect == 1) {
                        int bloodTestChoice = Menu.selectBloodTest(scanner);

                        if (bloodTestChoice == 1) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addTest("BLOOD TEST");
                            cclc.addPayment(1000);
                            cclc.addNameOfTest("Fasting Blood Sugar (FBS) ");
                            cclc.addTest(cclc.getTestType());
                            System.out.print("Enter blood sugar level in mmol/L (range 3.9-15.0): ");
                            double mmoValue = scanner.nextDouble();
                            c1.setMmoValue(mmoValue);
                            cclc.showResult();
                            c1.ShowFBS();
                        } else if (bloodTestChoice == 2) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("BLOOD TEST");
                            cclc.addNameOfTest("Random Blood Sugar (RBS)");
                            System.out.print("Enter blood sugar level in mmol/L (range 3.9-15.0): ");
                            double mmoValue = scanner.nextDouble();
                            c1.setMmoValue(mmoValue);
                            cclc.showResult();
                            c1.ShowRBS();
                        } else if (bloodTestChoice == 3) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("BLOOD TEST");
                            cclc.addNameOfTest("Cholesterol");
                            System.out.print("Enter cholesterol level in mmol/L (range 3.0-10.0): ");
                            double mmol = scanner.nextDouble();
                            c1.setMmoValue(mmol);
                            cclc.showResult();
                            c1.ShowCholesterol();
                        } else if (bloodTestChoice == 4) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("BLOOD TEST");
                            cclc.addNameOfTest("HDL Cholesterol");
                            System.out.print("Enter HDL cholesterol level in mmol/L (range 0.5-3.0): ");
                            double MmolVal = scanner.nextDouble();
                            c1.setMmoValue(MmolVal);
                            cclc.showResult();
                            c1.ShowHDL();
                        }

                    } else if (TestSelect == 2) {
                        int stoolTestChoice = Menu.selectStoolTest(scanner);

                        if (stoolTestChoice == 1) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("STOOL TEST");
                            cclc.addNameOfTest("Microscopic Examination");

                            System.out.print("Enter stool color (e.g. brown/yellow/green/black): ");
                            String color = scanner.nextLine();
                            c2.setColor(color);

                            System.out.print("Is there pus present? (positive/negative): ");
                            String pus = scanner.nextLine();
                            c2.setPus(pus);

                            System.out.print("Stool texture (e.g. formed/liquid/mucoid): ");
                            String Texture = scanner.nextLine();
                            c2.setTexture(Texture);

                            System.out.print("Blood Cells (0-2): ");
                            int bloodcells = scanner.nextInt();
                            c2.setbloodcells(bloodcells);

                            System.out.print("Parasite count (0-10): ");
                            int parasite = scanner.nextInt();
                            c2.setparasite(parasite);
                            cclc.showResult();
                            c2.ShowStoolTest();

                        } else if (stoolTestChoice == 2) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("STOOL TEST");
                            cclc.addNameOfTest("Fecal Occult Blood Test (FOBT)");
                            System.out.print("Enter Hemoglobin (g/dL) (12-18): ");
                            int hb = scanner.nextInt();
                            c2.setApproxHb(hb);
                            c2.Fobt();
                            cclc.showResult();
                        }
                    } else if (TestSelect == 3) {
                        int Drugtest = Menu.selectDrugTest(scanner);

                        if (Drugtest == 1) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("DRUG TEST");
                            cclc.addNameOfTest("Marijuana");
                            cclc.addTest(cclc.getTestType());
                            System.out.print("Enter drug level (0-100): ");
                            int DrugLevel = scanner.nextInt();
                            c3.setTestLevel1(DrugLevel);
                            cclc.showResult();
                            c3.DisplayMarijuanaTest();
                            
                        } else if (Drugtest == 2) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("DRUG TEST");
                            cclc.addNameOfTest("Cocaine");
                            cclc.addTest(cclc.getTestType());
                            System.out.print("Enter drug level (0-100): ");
                            int DrugLevel = scanner.nextInt();
                            c3.setTestLevel2(DrugLevel);
                            cclc.showResult();
                            c3.DisplayCocaineTest();

                        } else if (Drugtest == 3) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("DRUG TEST");
                            cclc.addNameOfTest("Opioids");
                            cclc.addTest(cclc.getTestType());
                            System.out.print("Enter drug level (0-100): ");
                            int DrugLevel = scanner.nextInt();
                            c3.setTestLevel3(DrugLevel);
                            cclc.showResult();
                            c3.DisplayOpioidTest();
                        } else if (Drugtest == 4) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("DRUG TEST");
                            cclc.addNameOfTest("Alcohol");
                            cclc.addTest(cclc.getTestType());
                            System.out.print("Enter drug level (0-100): ");
                            int DrugLevel = scanner.nextInt();
                            c3.setTestLevel4(DrugLevel);
                            cclc.showResult();
                            c3.DisplayAlchoholTest();
                        }
                    } else if (TestSelect == 4) {
                        int UrineTest = Menu.selectUrinalysisTest(scanner);

                        if (UrineTest == 1) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("URINALYSIS");
                            cclc.addNameOfTest("Macroscopic Examination");
                            System.out.print("Enter urine color: (Clear/White/Yellow/Orange/Red/Brown): ");
                            String color = scanner.nextLine();
                            c4.setColor(color);

                            System.out.print("Is there presence of turbidity? (None/Transparent/SlightlyCloudy/Cloudy/Turbid/Milky/Opaque): ");
                            String turbidity = scanner.nextLine();
                            c4.setClarity(turbidity);

                            System.out.print("Enter urine odor: (None/Faint/Mild/Strong/Pungent/Sweet/Fruity/Ammonia-like/Foul): ");
                            String odor = scanner.nextLine();
                            c4.setOrdor(odor);

                            System.out.print("Enter urine volume in mL (20-2000): ");
                            int volume = scanner.nextInt();
                            c4.setVolume(volume);
                            cclc.showResult();
                            c4.DisplayUrinalysis1();

                        } else if (UrineTest == 2) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("URINALYSIS");
                            cclc.addNameOfTest("Chemical Examination");
                            System.out.print("Enter urine pH level (4-10): ");
                            int phlevel = scanner.nextInt();
                            c4.setPhlevel(phlevel);
                            System.out.print("Enter urine specific gravity (SG) (1005-1030): ");
                            double SG = scanner.nextDouble();
                            c4.setSG(SG);
                            scanner.nextLine();
                            System.out.print("Enter glucose in urine (None/Present): ");
                            String glucose = scanner.nextLine();
                            c4.setGlucose(glucose);
                            System.out.print("Enter protein in urine (None/Present): ");
                            String protein = scanner.nextLine();
                            c4.setProtein(protein);
                            System.out.print("Enter urine ketones level (Negative/Trace/Small/Moderate/Large): ");
                            String ketones = scanner.nextLine();
                            c4.setKetones(ketones);
                            System.out.print("Enter urine blood level (Negative/Trace/Small/Moderate/Large): ");
                            String blood = scanner.nextLine();
                            c4.setBlood(blood);
                            System.out.print("Enter urine bilirubin level (Negative/Trace/Small/Moderate/Large): ");
                            String bilirubin = scanner.nextLine();
                            c4.setBilirubin(bilirubin);
                            System.out.print("Enter urine urobilinogen level in mg/dL (0-8): ");
                            int urobilinogen = scanner.nextInt();
                            c4.setUrobilinogen(urobilinogen);
                            scanner.nextLine();
                            System.out.print("Enter urine leukocyte level (Negative/Trace/Small/Moderate/Large): ");
                            String leukocyte = scanner.nextLine();
                            c4.setLeukocyte(leukocyte);
                            cclc.showResult();
                            c4.DisplayUrinalysis2();
                            
                        }
                    } else if (TestSelect == 5) {
                        int CancerTest = Menu.selectCancerTest(scanner);
                        if (CancerTest == 1) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Complete Blood Count (CBC)");
                            System.out.print("Enter WBC Count (cells/mcL) (4500-11000): ");
                            int WBCCount = scanner.nextInt();
                            c5.setWBCCount(WBCCount);

                            System.out.print("Enter RBC Count (million cells/mcL) (4-6): ");
                            int RBCCount = scanner.nextInt();
                            c5.setRBCCount(RBCCount);

                            System.out.print("Enter Hemoglobin (g/dL) (12-18): ");
                            int Hemoglobin = scanner.nextInt();
                            c5.setHemoglobin(Hemoglobin);

                            System.out.print("Enter Hematocrit (%) (38-50): ");
                            int Hematocrit = scanner.nextInt();
                            c5.setHematocrit(Hematocrit);

                            System.out.print("Enter MCV (fL) (80-100): ");
                            int MCV = scanner.nextInt();
                            c5.setMCV(MCV);

                            System.out.print("Enter MCH (pg) (27-33): ");
                            int MCH = scanner.nextInt();
                            c5.setMCH(MCH);

                            System.out.print("Enter MCHC (g/dL) (32-36): ");
                            int MCHC = scanner.nextInt();
                            c5.setMCHC(MCHC);

                            System.out.print("Enter Platelet Count (cells/mcL) (150000-450000): ");
                            int PlateletCount = scanner.nextInt();
                            c5.setPlateletCount(PlateletCount);

                            System.out.print("Enter Neutrophils (%) (40-60): ");
                            int Neutrophils = scanner.nextInt();
                            c5.setNeutrophils(Neutrophils);

                            System.out.print("Enter Lymphocytes (%) (20-40): ");
                            int Lymphocytes = scanner.nextInt();
                            c5.setLymphocytes(Lymphocytes);
                            cclc.showResult();
                            c5.DisplayCompleteBloodCount();
                        } else if (CancerTest == 2) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Prostate-Specific Antigen (PSA)");
                            System.out.print("Enter PSA level in ng/mL (0-20): ");
                            double psaLevel = scanner.nextDouble();
                            c5.setPsa(psaLevel);
                            cclc.showResult();
                            c5.DisplayPSA();
                        } else if (CancerTest == 3) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Carcinoembryonic Antigen (CEA)");
                            System.out.print("Enter CEA level in ng/mL (0-10): ");
                            double ceaLevel = scanner.nextDouble();
                            c5.setCea(ceaLevel);
                            cclc.showResult();
                            c5.DisplayCEA();
                        } else if (CancerTest == 4) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Alpha-Fetoprotein (AFP)");
                            System.out.print("Enter AFP level in ng/mL (0-50): ");
                            double afpLevel = scanner.nextDouble();
                            c5.setAfp(afpLevel);
                            cclc.showResult();
                            c5.AFP();
                        } else if (CancerTest == 5) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Cancer Antigen 125 (CA-125)");
                            System.out.print("Enter CA-125 level in U/mL (0-100): ");
                            double ca125Level = scanner.nextDouble();
                            c5.setCa125(ca125Level);
                            cclc.showResult();
                            c5.CA125();
                        } else if (CancerTest == 6) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Cancer Antigen 19-9 (CA19-9)");
                            System.out.print("Enter CA19-9 level in U/mL (0-200): ");
                            double ca199Level = scanner.nextDouble();
                            c5.setCa199(ca199Level);
                            cclc.showResult();
                            c5.CA199();
                        } else if (CancerTest == 7) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("Human Chorionic Gonadotropin (hCG)");
                            System.out.print("Enter hCG level in mIU/mL (0-1000): ");
                            double hcgLevel = scanner.nextDouble();
                            c5.setHcg(hcgLevel);
                            cclc.showResult();
                            c5.HCG();
                        } else if (CancerTest == 8) {
                            System.out.println("LAB TEST " + (i + 1));
                            cclc.addPayment(1000);
                            cclc.addTest("CANCER TEST");
                            cclc.addNameOfTest("BRCA1 Gene Mutation");
                            System.out.print("Enter BRCA1 mutation status (Positive/Negative): ");
                            String mutationStatus = scanner.next();
                            c5.setBRCA1(mutationStatus);
							cclc.showResult();
							c5.BRCA1();
						}
					}
				}
			} else if (option == 2) {
				cclc.showHistory();
            }
        }
        scanner.close();
    }
    
}
