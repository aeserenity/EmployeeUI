
import java.awt.*;
import javax.swing.*;

/**
 * Simple Swing UI for managing a short list of employees.
 * - Shows a list of employees
 * - Allows adding, removing, and viewing details
 */
public class EmployeeUI extends JFrame {
	private DefaultListModel<Employee> listModel;
	private JList<Employee> employeeList;
	private JButton addButton;

	public EmployeeUI() {
		super("Employee UI");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(600, 350);
		setLocationRelativeTo(null);
		listModel = new DefaultListModel<>();
		employeeList = new JList<>(listModel);
		employeeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		employeeList.setCellRenderer(new EmployeeCellRenderer());
		JScrollPane scroll = new JScrollPane(employeeList);

		addButton = new JButton("Add Employee");
		addButton.addActionListener(e -> showAddEmployeeDialog());

		JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		mainPanel.add(new JLabel("Employee List:"), BorderLayout.NORTH);
		mainPanel.add(scroll, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel();
		buttonPanel.add(addButton);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		add(mainPanel);

		// sample data
		listModel.addElement(new FullTimeEmployee("Jane", "Doe", 30, "HR"));
		listModel.addElement(new PartTimeEmployee("John", "Smith", 22, "Support", 20, 15.5));
	}

	private void showAddEmployeeDialog() {
	JTextField first = new JTextField();
	JTextField last = new JTextField();
	JTextField age = new JTextField();
	JTextField dept = new JTextField();
	JComboBox<String> type = new JComboBox<>(new String[] {"Full-time", "Part-time"});
	JTextField salary = new JTextField("50000");
	JTextField hours = new JTextField("0");
	JTextField rate = new JTextField("0");

    Dimension fieldSize = new Dimension(140, 24);
	first.setPreferredSize(fieldSize);
	last.setPreferredSize(fieldSize);
	age.setPreferredSize(fieldSize);
	dept.setPreferredSize(fieldSize);
	salary.setPreferredSize(fieldSize);
	hours.setPreferredSize(fieldSize);
	rate.setPreferredSize(fieldSize);

		// Input verifiers: validate fields (no UI decoration here - errors will be shown on submit)
		class NonEmptyVerifier extends InputVerifier {
			public NonEmptyVerifier(String fieldName) { }
			@Override
			public boolean verify(JComponent input) {
				String v = ((JTextField) input).getText().trim();
				return !v.isEmpty();
			}
		}

		class IntegerVerifier extends InputVerifier {
			public IntegerVerifier(String fieldName) { }
			@Override
			public boolean verify(JComponent input) {
				String v = ((JTextField) input).getText().trim();
				try {
					int val = Integer.parseInt(v);
					return val >= 0;
				} catch (Exception ex) {
					return false;
				}
			}
		}

		class DoubleVerifier extends InputVerifier {
			public DoubleVerifier(String fieldName) { }
			@Override
			public boolean verify(JComponent input) {
				String v = ((JTextField) input).getText().trim();
				try {
					double val = Double.parseDouble(v);
					return val >= 0.0;
				} catch (Exception ex) {
					return false;
				}
			}
		}

		// Attach verifiers
		first.setInputVerifier(new NonEmptyVerifier("First name"));
		last.setInputVerifier(new NonEmptyVerifier("Last name"));
		dept.setInputVerifier(new NonEmptyVerifier("Department"));
		age.setInputVerifier(new IntegerVerifier("Age"));
		salary.setInputVerifier(new DoubleVerifier("Base salary"));
		hours.setInputVerifier(new DoubleVerifier("Hours worked"));
		rate.setInputVerifier(new DoubleVerifier("Rate per hour"));

		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(4, 4, 4, 4);
		c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("First Name:"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(first, c);
		c.gridx = 0; c.gridy = 1; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Last Name:"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(last, c);
		c.gridx = 0; c.gridy = 2; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Age:"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(age, c);
		c.gridx = 0; c.gridy = 3; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Department:"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(dept, c);
		c.gridx = 0; c.gridy = 4; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Type:"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(type, c);
		c.gridx = 0; c.gridy = 5; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Base Salary (Full-time):"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(salary, c);
		c.gridx = 0; c.gridy = 6; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Hours Worked (Part-time):"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(hours, c);
		c.gridx = 0; c.gridy = 7; c.anchor = GridBagConstraints.LINE_END; panel.add(new JLabel("Rate per Hour (Part-time):"), c);
		c.gridx = 1; c.anchor = GridBagConstraints.LINE_START; panel.add(rate, c);

		// toggle fields when type changes
		type.addActionListener(a -> {
			boolean pt = "Part-time".equals(type.getSelectedItem());
			salary.setEnabled(!pt);
			hours.setEnabled(pt);
			rate.setEnabled(pt);
		});
		type.setSelectedIndex(0);

		int res = JOptionPane.showConfirmDialog(this, panel, "Add Employee", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		if (res != JOptionPane.OK_OPTION) return;

		// Validate fields and collect results
		java.util.List<String> errors = new java.util.ArrayList<>();
		boolean okFirst = first.getInputVerifier().verify(first);
		boolean okLast = last.getInputVerifier().verify(last);
		boolean okDept = dept.getInputVerifier().verify(dept);
		boolean okAge = age.getInputVerifier().verify(age);
		if (!okFirst) errors.add("First name is required");
		if (!okLast) errors.add("Last name is required");
		if (!okDept) errors.add("Department is required");
		if (!okAge) errors.add("Age must be a non-negative integer");
		boolean isPT = "Part-time".equals(type.getSelectedItem());
		boolean okSalary = true, okHours = true, okRate = true;
		if (isPT) {
			okHours = hours.getInputVerifier().verify(hours);
			okRate = rate.getInputVerifier().verify(rate);
			if (!okHours) errors.add("Hours worked must be a non-negative number");
			if (!okRate) errors.add("Rate per hour must be a non-negative number");
		} else {
			okSalary = salary.getInputVerifier().verify(salary);
			if (!okSalary) errors.add("Base salary must be a non-negative number");
		}
		if (!errors.isEmpty()) {
			// Show single dialog with all errors and focus the first problematic field
			JOptionPane.showMessageDialog(this, String.join("\n", errors), "Input errors", JOptionPane.ERROR_MESSAGE);
			if (!okFirst) { first.requestFocusInWindow(); return; }
			if (!okLast) { last.requestFocusInWindow(); return; }
			if (!okDept) { dept.requestFocusInWindow(); return; }
			if (!okAge) { age.requestFocusInWindow(); return; }
			if (isPT) {
				if (!okHours) { hours.requestFocusInWindow(); return; }
				if (!okRate) { rate.requestFocusInWindow(); return; }
			} else {
				if (!okSalary) { salary.requestFocusInWindow(); return; }
			}
		}

		try {
			String f = first.getText().trim();
			String l = last.getText().trim();
			int aVal = Integer.parseInt(age.getText().trim());
			String d = dept.getText().trim();
			if ("Full-time".equals(type.getSelectedItem())) {
				double sVal = Double.parseDouble(salary.getText().trim());
				FullTimeEmployee ft = new FullTimeEmployee(f, l, aVal, d);
				ft.setSalary(sVal);
				listModel.addElement(ft);
				JOptionPane.showMessageDialog(this, "Net Pay: " + String.format("%.2f", ft.calculatePay()), "Net Pay", JOptionPane.INFORMATION_MESSAGE);
			} else {
				double h = Double.parseDouble(hours.getText().trim());
				double r = Double.parseDouble(rate.getText().trim());
				PartTimeEmployee ptEmp = new PartTimeEmployee(f, l, aVal, d, h, r);
				listModel.addElement(ptEmp);
				JOptionPane.showMessageDialog(this, "Net Pay: " + String.format("%.2f", ptEmp.calculatePay()), "Net Pay", JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Invalid number: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new EmployeeUI().setVisible(true));
	}

	// Custom cell renderer for better formatting
	private static class EmployeeCellRenderer extends DefaultListCellRenderer {
		@Override
		public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
			JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
			if (value instanceof Employee) {
				Employee e = (Employee) value;
				String info;
				String type;
				if (e instanceof PartTimeEmployee) {
					type = "Part-time";
					PartTimeEmployee pt = (PartTimeEmployee) e;
					info = String.format("[%s] %s %s | Age: %d | Dept: %s | Pay: %.2f | Rate: %.2f | Hours Worked: %.2f",
						type, pt.getFirstName(), pt.getLastName(), pt.getAge(), pt.getDepartment(), pt.calculatePay(), pt.getRatePerHour(), pt.getHoursWorked());
				} else {
					type = "Full-time";
					info = String.format("[%s] %s %s | Age: %d | Dept: %s | Pay: %.2f",
						type, e.getFirstName(), e.getLastName(), e.getAge(), e.getDepartment(), e.calculatePay());
				}
				label.setText(info);
			}
			return label;
		}
	}
}

