import java.util.InputMismatchException;
import java.util.Scanner;
public class payrollsys{
    // Withhold Fanum Tax
    public static double WHTAX(double salary, double overtime){
        double computedWHTAX;
        double gross_ot = (salary/2) + overtime;
        if (gross_ot>20833){
            gross_ot -= 20833;
            double basetax = 0;
            computedWHTAX = (gross_ot*0.15) + basetax;
            return computedWHTAX;
        }
        else if (gross_ot>33333){
            gross_ot -= 33333;
            double basetax = 1875;
            computedWHTAX = (gross_ot*0.20) + basetax;
            return computedWHTAX;
        }
        else if (gross_ot>66667){
            gross_ot -= 66667;
            double basetax = 8542;
            computedWHTAX = (gross_ot*0.25) + basetax;
            return computedWHTAX;
        }
        else if (gross_ot >166667){
            gross_ot -= 166667;
            double basetax = 33542;
            computedWHTAX = (gross_ot*0.30) + basetax;
            return computedWHTAX;
        }
        else if (gross_ot > 666667){
            gross_ot -= 666667;
            double basetax = 183542;
            computedWHTAX = (gross_ot*0.35) + basetax;
            return computedWHTAX;
        }
        else{
            return 0;
        }
    }
    // dedaksean
    public static double[] deduc (double grosspay, int absent, double rate){
        double[] total = new double[4];
        double sss = (grosspay*0.05)/2;
        if(sss>875){
            sss = 875;
        }
        double philhealth = (grosspay*0.025)/2;
        if (philhealth >1250){
            philhealth = 1250;
        }
        double pagibig = (grosspay*0.02)/2;
        if(pagibig > 100){
            pagibig = 100;
        }
        double absentkaltas = rate*absent;
        total[0] = sss;
        total[1] = philhealth;
        total[2] = pagibig;
        total[3] = absentkaltas;
        return total;
    }
    // Absint
    public static int absent(int attend, String status){
        if (status.equals("C")){
            return 0;
        }
        int computationABSENT = 10 - attend;
        return computationABSENT;
    }
    // arly or deli wej
    public static double rate(double salary,String status){
        if (status.equals("R") || status.equals("P")){
            double computedHOURLY = salary/160; //20 days * 8 hrs = 160
            return computedHOURLY;
        }
        else{
            double computedDAILY = salary / 8;
            return computedDAILY;
        }
    }
    // OT Rate
    public static double Otr (double rate, int othours){
        double computationOTR = rate*1.3*othours;
        return computationOTR;
    }
    //grospei
    public static double GrossPay (double salary, double ot, String status,int days){
        if(status.equals("R") || status.equals("P")){
        double computationGP = (salary/2) + ot;
        return computationGP;
        }
        else{
           double computationGP = (salary*days) + ot;
           return computationGP;
        }
    }
    // netpei
    public static double NetPay (double gross, double deduction, double tax){
        double computationNETPAY = gross - deduction - tax;
        return computationNETPAY;
    }
    public static void main(String[] args){
        int ecutoff;
        String estat;
        double esr;
        int edhworked;
        int eoth;
        Scanner input = new Scanner(System.in);
        System.out.println("\n\t\t\t===EMPLOYEE PAYROLL CALCULATOR===");
        System.out.print("Enter Employee ID\t\t\t\t\t\t\t: ");
        String eid = input.nextLine();
        System.out.print("Enter Employee Name\t\t\t\t\t\t\t: ");
        String ename = input.nextLine();
        while(true){
            System.out.print("Enter Cut-Off ([1] 1-15th, [2] 16-30th)\t\t\t\t\t: ");
            try{
                ecutoff = input.nextInt();
                input.nextLine();
                if(ecutoff!=1 && ecutoff != 2){
                    System.out.println("=============================================================================");
                    System.out.println("                          Please enter a valid choice.                       ");
                    System.out.println("=============================================================================");
                }
                else{break;}

            }
            catch(InputMismatchException bakitstring){
                    System.out.println("=============================================================================");
                    System.out.println("                          Please enter a valid choice.                       ");
                    System.out.println("=============================================================================");
                    input.nextLine();
            }
        }
        while (true) {
            System.out.print("Enter Status ([R]egular, [P]robationary, [C]ontractual)\t\t\t: ");
            estat = input.nextLine().toUpperCase();
            if (!estat.equals("R")&&!estat.equals("P")&&!estat.equals("C")){
                    System.out.println("=============================================================================");
                    System.out.println("                         Please enter a valid status.                        ");
                    System.out.println("=============================================================================");
            }
            else{break;}
        }
        while(true){
            System.out.print("Enter Salary Rate (Monthly rate if Regular, Daily rate if Contractual)\t: ");
            try{
                esr = input.nextDouble();
                input.nextLine();
                if(esr<0){
                    System.out.println("=============================================================================");
                    System.out.println("                      Salary should not be less than 0!                      ");
                    System.out.println("=============================================================================");
                }
                else{
                    break;
                }
            }
            catch(InputMismatchException bakitstring){
                    System.out.println("=============================================================================");
                    System.out.println("                         Please enter a valid amount.                        ");
                    System.out.println("=============================================================================");
                    input.nextLine();
            }
        }
        while(true){
            System.out.print("Enter Days/Hours Worked\t\t\t\t\t\t\t: ");
            try{
                edhworked = input.nextInt();
                input.nextLine();
                if(edhworked >10 || edhworked<0){
                    System.out.println("=============================================================================");
                    System.out.println("                            Enter from 0-10 only.                            ");
                    System.out.println("=============================================================================");
                }
                else{break;}
            }
            catch(InputMismatchException bakitstring){
                    System.out.println("=============================================================================");
                    System.out.println("                         Please enter a valid amount.                        ");
                    System.out.println("=============================================================================");
                    input.nextLine();
            }
        }
        while(true){
            try{
                System.out.print("Enter OT Hours\t\t\t\t\t\t\t\t: ");
                eoth = input.nextInt();
                input.nextLine();
                if(eoth<0){
                    System.out.println("=============================================================================");
                    System.out.println("                     Overtime should not be less than 0.                     ");
                    System.out.println("=============================================================================");
                }
                else{break;}
            }
            catch(InputMismatchException bakitstring){
                    System.out.println("=============================================================================");
                    System.out.println("                         Please enter a valid amount.                        ");
                    System.out.println("=============================================================================");
                    input.nextLine();
            }
        }
        // Behind the scenes
        String workerstatus = (estat.equals("R"))? "Regular":(estat.equals("P"))? "Probationary":"Contractual";
        String cutoffperiod = (ecutoff==1)? "1st-15th" : "16th-30/31st";
        double workerrate= rate(esr,estat);
        double otS = Otr(workerrate, eoth);
        Double grosspay = GrossPay(esr, otS, estat,edhworked);
        int absentdays = absent(edhworked, estat);
        double[] deductions = deduc(grosspay, absentdays, workerrate);
        double totaldeduc = 0;
        for (int i=0; i<4; i++){
            totaldeduc += deductions[i] ;
        }
        double wtax = WHTAX(esr, otS);
        double netpay = NetPay(grosspay, totaldeduc, wtax);

        //Converting to 2 decimal places
        String otSS = String.format("%.2f", otS);
        String grosspayS = String.format("%.2f", grosspay);
        String esrS = String.format("%.2f", esr);
        String sssS = String.format("%.2f", deductions[0]);
        String philhealthS = String.format("%.2f", deductions[1]);
        String pagibigS = String.format("%.2f", deductions[2]);
        String absentS = String.format("%.2f", deductions[3]);
        String totaldeductS = String.format("%.2f", totaldeduc);
        String wtaxS = String.format("%.2f",wtax);
        String netpayS = String.format("%.2f", netpay);

        // Output
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("\t\t\t\tEMPLOYEE PAYSLIP");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Employee ID\t\t\t\t\t\t: "+eid);
        System.out.println("Employee Name\t\t\t\t\t\t: "+ename);
        System.out.println("Cut-Off Period \t\t\t\t\t\t: "+cutoffperiod);
        System.out.println("Employee Status\t\t\t\t\t\t: "+workerstatus);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Basic Salary \t\t\t\t\t\t: PHP "+esrS);
        System.out.println("Overtime Rate \t\t\t\t\t\t: PHP "+otSS);
        System.out.println("Gross Pay \t\t\t\t\t\t: PHP "+grosspayS);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("SSS (5%, max PHP 1750.00)\t\t\t\t: PHP "+sssS);
        System.out.println("PhilHealth (2.5%, max PHP 2500.00)\t\t\t: PHP "+philhealthS);
        System.out.println("PAG-IBIG (2%, max PHP 200.00)\t\t\t\t: PHP "+pagibigS);
        if(estat.equals("R")|| estat.equals("P")){
            System.out.println("Absents \t\t\t\t\t\t: PHP "+absentS);
        }
        System.out.println("Total Deductions\t\t\t\t\t: PHP "+totaldeductS);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Taxable Income \t\t\t\t\t\t: PHP "+grosspayS);
        System.out.println("Withheld tax \t\t\t\t\t\t: PHP "+wtaxS);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Net Pay \t\t\t\t\t\t: PHP "+netpayS);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("Programmed by \t\t\t\t\t\t: Raniel Dave B. Queda");
        input.close();
    }
}
