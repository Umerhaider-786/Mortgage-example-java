import javax.swing.JOptionPane;

public class ProcessMortgage {
    public static void main(String[] args) {
        Mortgage[] mortgages = new Mortgage[5];

        // Prompt user for the current interest rate
        String primeRateInput = JOptionPane.showInputDialog("Enter the current prime interest rate:");
        double primeRate = Double.parseDouble(primeRateInput);

        // Loop to collect mortgage details
        for (int i = 0; i < mortgages.length; i++) {
            String mortgageType = JOptionPane.showInputDialog("Enter mortgage type (Business/Personal):");

            String customerName = JOptionPane.showInputDialog("Enter customer name:");
            String amountInput = JOptionPane.showInputDialog("Enter the mortgage amount:");
            double amountOfMortgage = Double.parseDouble(amountInput);
            String termInput = JOptionPane.showInputDialog("Enter the term (1, 2, or 4 years):");
            int term = Integer.parseInt(termInput);

            if(term == 1 || term == 2 || term == 4) {
                if (mortgageType.equalsIgnoreCase("Business")) {
                    mortgages[i] = new BusinessMortgage(String.valueOf(i+1), customerName, amountOfMortgage, primeRate, term);
                } else if (mortgageType.equalsIgnoreCase("Personal")) {
                    mortgages[i] = new PersonalMortgage(String.valueOf(i+1), customerName, amountOfMortgage, primeRate, term);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid mortgage type. Please enter either 'Business' or 'Personal'.");
                    i--; // repeat this iteration
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid term. Please enter either 1, 2 or 4'.");
                i--; // repeat this iteration
            }


        }

        // Display all mortgage information
        StringBuilder allMortgagesInfo = new StringBuilder("All Mortgages:\n");
        for (Mortgage mortgage : mortgages) {
            allMortgagesInfo.append(mortgage.getMortgageInfo()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, allMortgagesInfo.toString());
    }
}
