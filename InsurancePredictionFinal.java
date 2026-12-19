import javax.swing.*;
import java.awt.*;

public class InsurancePredictionFinal {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Insurance Premium Prediction");
        frame.setSize(700, 900);
        frame.setMinimumSize(new Dimension(650, 800));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Title Panel
        JLabel titleLabel = new JLabel(
                "Insurance Premium Prediction",
                SwingConstants.CENTER);

        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(0, 102, 204));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        titlePanel.add(titleLabel, BorderLayout.CENTER);

        frame.add(titlePanel, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Personal Information
        JPanel personal = new JPanel(new GridLayout(4, 2, 10, 10));
        personal.setBorder(
                BorderFactory.createTitledBorder("Personal Information"));
        personal.setBackground(new Color(200, 255, 200));

        JTextField ageField = new JTextField();
        JTextField childrenField = new JTextField();
        JTextField dobField = new JTextField();

        JComboBox<String> genderCombo =
                new JComboBox<>(new String[]{"M", "F"});

        personal.add(new JLabel("Age:"));
        personal.add(ageField);

        personal.add(new JLabel("Gender:"));
        personal.add(genderCombo);

        personal.add(new JLabel("Children:"));
        personal.add(childrenField);

        personal.add(new JLabel("DOB:"));
        personal.add(dobField);

        // Health Information
        JPanel health = new JPanel(new GridLayout(4, 2, 10, 10));
        health.setBorder(
                BorderFactory.createTitledBorder("Health Information"));
        health.setBackground(new Color(255, 200, 230));

        JTextField bmiField = new JTextField();

        JComboBox<String> smokerCombo =
                new JComboBox<>(new String[]{"Yes", "No"});

        JComboBox<String> coverageCombo =
                new JComboBox<>(new String[]{
                        "Basic", "Premium", "Family", "Custom"
                });

        JComboBox<String> categoryCombo =
                new JComboBox<>(new String[]{
                        "Individual", "Family", "Corporate"
                });

        health.add(new JLabel("BMI:"));
        health.add(bmiField);

        health.add(new JLabel("Smoker:"));
        health.add(smokerCombo);

        health.add(new JLabel("Coverage:"));
        health.add(coverageCombo);

        health.add(new JLabel("Category:"));
        health.add(categoryCombo);

        // Income Information
        JPanel income = new JPanel(new GridLayout(4, 2, 10, 10));
        income.setBorder(
                BorderFactory.createTitledBorder("Income Information"));
        income.setBackground(new Color(200, 220, 255));

        JTextField incomeField = new JTextField();

        JComboBox<String> incomeTypeCombo =
                new JComboBox<>(new String[]{
                        "Salaried", "Business", "Other"
                });

        JComboBox<String> paymentCombo =
                new JComboBox<>(new String[]{
                        "Monthly", "Quarterly", "Yearly"
                });

        JComboBox<String> fundingCombo =
                new JComboBox<>(new String[]{
                        "Self", "Employer", "Government"
                });

        income.add(new JLabel("Income:"));
        income.add(incomeField);

        income.add(new JLabel("Income Type:"));
        income.add(incomeTypeCombo);

        income.add(new JLabel("Payment Type:"));
        income.add(paymentCombo);

        income.add(new JLabel("Funding Type:"));
        income.add(fundingCombo);

        // Remarks
        JPanel remarksPanel = new JPanel(new BorderLayout());
        remarksPanel.setBorder(
                BorderFactory.createTitledBorder("Remarks"));

        JTextArea remarksArea = new JTextArea(3, 20);
        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);

        remarksPanel.add(
                new JScrollPane(remarksArea),
                BorderLayout.CENTER);

        // Add Panels
        centerPanel.add(personal);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(health);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(income);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(remarksPanel);

        frame.add(
                new JScrollPane(centerPanel),
                BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 10, 5));

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 5));

        JComboBox<String> currencyCombo =
                new JComboBox<>(new String[]{
                        "USD ($)", "INR (₹)", "EUR (€)"
                });

        currencyCombo.setBackground(Color.YELLOW);

        JButton predict = new JButton("Predict Premium");
        predict.setBackground(new Color(0, 153, 0));
        predict.setForeground(Color.WHITE);
        predict.setFont(new Font("Segoe UI", Font.BOLD, 16));
        predict.setFocusPainted(false);

        JButton reset = new JButton("Reset");

        JButton exit = new JButton("Exit");
        exit.setBackground(Color.RED);
        exit.setForeground(Color.WHITE);
        exit.setFont(new Font("Segoe UI", Font.BOLD, 16));
        exit.setFocusPainted(false);

        buttonPanel.add(currencyCombo);
        buttonPanel.add(predict);
        buttonPanel.add(reset);
        buttonPanel.add(exit);

        // Result Label
        JLabel resultLabel = new JLabel(
                "Your premium will appear here.",
                SwingConstants.CENTER);

        resultLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 20));

        resultLabel.setForeground(new Color(204, 0, 0));

        resultLabel.setPreferredSize(new Dimension(650, 45));
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bottomPanel.add(buttonPanel);
        bottomPanel.add(resultLabel);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Predict Button Action
        predict.addActionListener(e -> {

            try {

                if (ageField.getText().trim().isEmpty()
                        || childrenField.getText().trim().isEmpty()
                        || bmiField.getText().trim().isEmpty()
                        || incomeField.getText().trim().isEmpty()) {

                    resultLabel.setText("Fill all numeric fields!");
                    return;
                }

                int age = Integer.parseInt(ageField.getText().trim());

                int children = Integer.parseInt(
                        childrenField.getText().trim());

                double bmi = Double.parseDouble(
                        bmiField.getText().trim());

                double incomeAmt = Double.parseDouble(
                        incomeField.getText().trim());

                if (age <= 0 || age > 120
                        || children < 0 || bmi <= 0
                        || incomeAmt < 0) {

                    resultLabel.setText("Enter valid values!");
                    return;
                }

                String gender =
                        (String) genderCombo.getSelectedItem();

                String smoker =
                        ((String) smokerCombo.getSelectedItem())
                                .toLowerCase();

                String coverage =
                        (String) coverageCombo.getSelectedItem();

                // Sample Premium Calculation
                double premium = 200 + age * 5
                        + bmi * 2
                        + children * 50
                        + (smoker.equals("yes") ? 200 : 0);

                if (coverage.equalsIgnoreCase("premium")) {
                    premium += 100;
                } else if (coverage.equalsIgnoreCase("family")) {
                    premium += 150;
                } else if (coverage.equalsIgnoreCase("custom")) {
                    premium += 200;
                }

                if (gender.equals("F")) {
                    premium *= 0.95;
                }

                // Currency Conversion
                String selectedCurrency =
                        (String) currencyCombo.getSelectedItem();

                double displayPremium = premium;
                String symbol = "$";

                switch (selectedCurrency) {

                    case "INR (₹)":
                        symbol = "₹";
                        displayPremium = premium * 82;
                        break;

                    case "EUR (€)":
                        symbol = "€";
                        displayPremium = premium * 0.93;
                        break;

                    case "USD ($)":
                        symbol = "$";
                        break;
                }

                resultLabel.setText(
                        "Predicted Premium: " + symbol
                                + String.format("%.2f", displayPremium));

            } catch (NumberFormatException ex) {

                resultLabel.setText("Invalid numeric input!");

            } catch (Exception ex) {

                resultLabel.setText("Something went wrong!");

            }

        });

        // Reset Button Action
        reset.addActionListener(e -> {

            ageField.setText("");
            childrenField.setText("");
            bmiField.setText("");
            incomeField.setText("");
            dobField.setText("");

            genderCombo.setSelectedIndex(0);
            smokerCombo.setSelectedIndex(0);
            coverageCombo.setSelectedIndex(0);
            categoryCombo.setSelectedIndex(0);

            incomeTypeCombo.setSelectedIndex(0);
            paymentCombo.setSelectedIndex(0);
            fundingCombo.setSelectedIndex(0);

            remarksArea.setText("");

            currencyCombo.setSelectedIndex(0);

            resultLabel.setText(
                    "Your premium will appear here.");

        });

        // Exit Button Action
        exit.addActionListener(e -> frame.dispose());

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
