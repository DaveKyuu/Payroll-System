import java.util.InputMismatchException;
import java.util.Scanner;
public class display{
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
        double workerrate= formulaMethods.rate(esr,estat);
        double otS = formulaMethods.Otr(workerrate, eoth);
        Double grosspay = formulaMethods.GrossPay(esr, otS, estat,edhworked);
        int absentdays = formulaMethods.absent(edhworked, estat);
        double[] deductions = formulaMethods.deduc(grosspay, absentdays, workerrate);
        double totaldeduc = 0;
        for (int i=0; i<4; i++){
            totaldeduc += deductions[i] ;
        }
        double wtax = formulaMethods.WHTAX(esr, otS);
        double netpay = formulaMethods.NetPay(grosspay, totaldeduc, wtax);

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
