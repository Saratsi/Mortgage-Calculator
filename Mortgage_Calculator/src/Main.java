public class Main {
    public static void main(String[] args){

        final byte MONTHS = 12;

        int principal = (int) Console.readNumber("Principal: ",1_000,1_000_000);
        float yearlyInterestRate = (float) Console.readNumber("Annual Interest Rate: ",1,30);
        int years = (int) Console.readNumber("Period(years): ",1,30);

        int payments = years * MONTHS;

        Calculator calculator = new Calculator(principal,yearlyInterestRate,payments);
        MortgageReport report = new MortgageReport(calculator);

        report.printSchedule();
    }
}