public class formulaMethods{
    // Withheld tax
    public static double WHTAX(double grosspay){
        double computedWHTAX;
        if (grosspay > 666667){
            grosspay -= 666667;
            double basetax = 183542;
            computedWHTAX = (grosspay*0.35) + basetax;
            return computedWHTAX;
        }
        else if (grosspay >166667){
            grosspay -= 166667;
            double basetax = 33542;
            computedWHTAX = (grosspay*0.30) + basetax;
            return computedWHTAX;
        }
        else if (grosspay>66667){
            grosspay -= 66667;
            double basetax = 8542;
            computedWHTAX = (grosspay*0.25) + basetax;
            return computedWHTAX;
        }
        else if (grosspay>33333){
            grosspay -= 33333;
            double basetax = 1875;
            computedWHTAX = (grosspay*0.20) + basetax;
            return computedWHTAX;
        }
        else if (grosspay>20833){
            grosspay -= 20833;
            double basetax = 0;
            computedWHTAX = (grosspay*0.15) + basetax;
            return computedWHTAX;
        }
        else{
            return 0;
        }
    }
    // deduction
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
    // hourly/daily rate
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
    // grosspay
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
    // netpay
    public static double NetPay (double gross, double deduction, double tax){
        double computationNETPAY = gross - deduction - tax;
        return computationNETPAY;
    }
}
