import java.text.NumberFormat;

public class Calculator {

    private final static byte PERCENT = 100;
    private final static byte MONTHS = 12;

    private int principal;
    private float yearlyInterestRate;
    private int payments;

    public Calculator(int principal,float yearlyInterest,int payments){
        this.principal = principal;
        this.yearlyInterestRate = yearlyInterest;
        this.payments = payments;
    }

    public double calculateMortgage(){
        float monthlyInterestRate = getMonthlyInterest();

        double mortgage = principal *
                (monthlyInterestRate * (Math.pow((1+monthlyInterestRate),payments))
                        / ((Math.pow((1+monthlyInterestRate),payments))-1));

        return mortgage;
    }

    public double calculateRemainingLoan( int madePayments){

        float monthlyInterestRate = getMonthlyInterest();

        double remainingLoan = principal *
                ((Math.pow((1 + monthlyInterestRate),payments)-(Math.pow((1 + monthlyInterestRate),madePayments))))
                / ((Math.pow((1+monthlyInterestRate),payments))-1);

        return remainingLoan;
    }

    public double[] getRemainingBalances(){
        double[] balances = new double[payments];
        for(int madePayments = 1; payments >=madePayments; madePayments++) {
            double remainingLoan = calculateRemainingLoan(madePayments);
            balances[madePayments - 1] = remainingLoan;
        }
        return balances;
    }

    private float getMonthlyInterest(){
        return yearlyInterestRate / PERCENT / MONTHS;
    }
}
