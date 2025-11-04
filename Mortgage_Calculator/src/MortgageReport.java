import java.text.NumberFormat;

public class MortgageReport {

    private final NumberFormat currency;
    private final Calculator calculator;

    public MortgageReport(Calculator calculator){
        this.calculator = calculator;
        currency = NumberFormat.getCurrencyInstance();
    }

    public void printSchedule() {
        double mortgage = calculator.calculateMortgage();
        String mortgageFormated = currency.format(mortgage);

        System.out.println("\nMORTGAGE\n" +
                "--------\n" +
                "Monthly Payments: " + mortgageFormated +
                "\n\nPAYMENT SCHEDULE\n" +
                "----------------");
        for(double balance : calculator.getRemainingBalances()){
            System.out.println(currency.format(balance));
        }
    }
}
