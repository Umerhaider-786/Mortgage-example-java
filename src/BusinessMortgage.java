public class BusinessMortgage extends Mortgage {
    public BusinessMortgage(String mortgageNumber, String customerName, double amountOfMortgage, double primeRate, int term) {
        super(mortgageNumber, customerName, amountOfMortgage, primeRate + 3, term);
    }

    @Override
    public double calculateTotalOwed() {
        return getAmountOfMortgage() + (getAmountOfMortgage() * getInterestRate() / 100 * getTerm());
    }
}
