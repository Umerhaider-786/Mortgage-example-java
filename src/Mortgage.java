public abstract class Mortgage implements MortgageConstants {
    private String mortgageNumber;
    private String customerName;
    private double amountOfMortgage;
    private double interestRate;
    private int term;

    public Mortgage(String mortgageNumber, String customerName, double amountOfMortgage, double interestRate, int term) {
        if (amountOfMortgage > MAX_MORTGAGE_AMOUNT) {
            throw new IllegalArgumentException("Mortgage amount cannot exceed " + MAX_MORTGAGE_AMOUNT);
        }
        this.mortgageNumber = mortgageNumber;
        this.customerName = customerName;
        this.amountOfMortgage = amountOfMortgage;
        this.interestRate = interestRate;

        // Set term to SHORT_TERM if not valid
        if (term != SHORT_TERM && term != MEDIUM_TERM && term != LONG_TERM) {
            this.term = SHORT_TERM;
        } else {
            this.term = term;
        }
    }

    public abstract double calculateTotalOwed();

    public String getMortgageInfo() {
        return "Mortgage Number: " + mortgageNumber + "\n" +
                "Customer Name: " + customerName + "\n" +
                "Amount of Mortgage: " + amountOfMortgage + "\n" +
                "Interest Rate: " + interestRate + "%\n" +
                "Term: " + term + " year(s)\n" +
                "Total Amount Owed: $" + calculateTotalOwed();
    }

    public double getAmountOfMortgage() {
        return amountOfMortgage;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTerm() {
        return term;
    }
}
