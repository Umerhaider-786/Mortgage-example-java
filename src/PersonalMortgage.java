public class PersonalMortgage extends Mortgage {
    public PersonalMortgage(String mortgageNumber, String customerName, double amountOfMortgage, double primeRate, int term) {
        super(mortgageNumber, customerName, amountOfMortgage, primeRate + 4, term);
    }

    @Override
    public double calculateTotalOwed() {
        return getAmountOfMortgage() + (getAmountOfMortgage() * getInterestRate() / 100 * getTerm());
    }
}
