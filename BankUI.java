import javax.swing.*;
import java.awt.*;

public class BankUI extends JFrame {

	private final JTextField amountField = new JTextField(15);
	private final JComboBox<String> bankCombo = new JComboBox<>(new String[]{"SBI", "ICICI", "AXIS"});
	private final JLabel interestValLabel = new JLabel("");
	private final JLabel totalValLabel = new JLabel("");

	public BankUI() {
		initUI();
	}

	private void initUI() {
		setTitle("Bank Interest Calculator");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(420, 250);
		setLocationRelativeTo(null);

		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(6, 6, 6, 6);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		gbc.gridx = 0; gbc.gridy = 0;
		panel.add(new JLabel("Bank:"), gbc);
		gbc.gridx = 1; panel.add(bankCombo, gbc);

		gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Deposit amount:"), gbc);
		gbc.gridx = 1; panel.add(amountField, gbc);

		JButton calc = new JButton("Calculate");
		gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; panel.add(calc, gbc);

		gbc.gridwidth = 1;
		gbc.gridx = 0; gbc.gridy = 3; panel.add(new JLabel("Interest:"), gbc);
		gbc.gridx = 1; panel.add(interestValLabel, gbc);

		gbc.gridx = 0; gbc.gridy = 4; panel.add(new JLabel("Total amount:"), gbc);
		gbc.gridx = 1; panel.add(totalValLabel, gbc);

		add(panel);

		calc.addActionListener(e -> calculate());
	}

	private void calculate() {
		String amountText = amountField.getText().trim();
		if (amountText.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a deposit amount.", "Input error", JOptionPane.ERROR_MESSAGE);
			amountField.requestFocus();
			return;
		}

		double amount;
		try {
			amount = Double.parseDouble(amountText);
			if (Double.isNaN(amount) || Double.isInfinite(amount)) throw new NumberFormatException();
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount (e.g., 1000 or 1000.50).", "Input error", JOptionPane.ERROR_MESSAGE);
			amountField.requestFocus();
			return;
		}

		if (amount < 0) {
			JOptionPane.showMessageDialog(this, "Amount must be non-negative.", "Input error", JOptionPane.ERROR_MESSAGE);
			amountField.requestFocus();
			return;
		}

		String bankName = (String) bankCombo.getSelectedItem();
        
        
        // polymorphism in action
		Bank bank = Bank.createBank(bankName);
		float rate = bank.getRateOfInterest();
		double interest = amount * rate / 100.0;
		double total = amount + interest;

		interestValLabel.setText(String.format("%.2f (%.2f%%)", interest, rate));
		totalValLabel.setText(String.format("%.2f", total));
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			BankUI ui = new BankUI();
			ui.setVisible(true);
		});
	}
}
