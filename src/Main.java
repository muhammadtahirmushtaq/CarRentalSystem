 
import java.awt.*;
import javax.swing.*;
//             Abstraction
abstract class Vehicle {
    private String name;
    private int dailyRate;
    private String vehicleId;
    public Vehicle(String name,int dailyRate,String vehicleId){
        this.name = name;
        this.dailyRate = dailyRate;
        this.vehicleId = vehicleId;
    }
    // this method show username and Vehicle Model 
    // 44 line code
    public abstract String getDescription();
    //  This method show Vehicle Type such as mehran,audi etc.
    public abstract String getVehicleType();
    // This method show Calc Rent for All Vehicle.
    public int calculateRent(int days) {
        return days*dailyRate;
    }
    public String getName() { return name; }
    public int getDailyRate() { return dailyRate; }
    public String getVehicleId() { return vehicleId; }

    public void setName(String name) { this.name = name; }
    public void setDailyRate(int dailyRate) { this.dailyRate = dailyRate; }
}
// Inheritance and Polymorphism
// Inheritance from Vehicle class
// MultiLevel Inheritance
class Car extends Vehicle {
    private String model;
    public Car(String name, int dailyRate, String vehicleId, String model) {
        super(name, dailyRate, vehicleId);
        this.model = model;
    }
    @Override
    public String getDescription() {
        return getName() + " - " + model;
    }
    @Override
    public String getVehicleType() {
        return "Car";
    }
    public String getModel() { return model; }
}
// Car types
class Civic extends Car {
    public Civic(String vehicleId) {
        super("Civic", 2000,vehicleId, "Honda Civic - Reliable sedan");
    }
}
class Mehran extends Car {
    public Mehran(String vehicleId) {
        super("Mehran", 1500,vehicleId, "Suzuki Mehran - Economy car");
    }
}
class Corolla extends Car {
    public Corolla(String vehicleId) {
        super("Corolla", 2500,vehicleId, "Toyota Corolla - Popular choice");
    }
}
class Audi extends Car {
    public Audi(String vehicleId) {
        super("Audi", 4000,vehicleId, "Audi - Luxury vehicle");
    }
}
class Alto extends Car {
    public Alto(String vehicleId) {
        super("Alto", 1200, vehicleId, "Suzuki Alto - Budget friendly");
    }
}
// Encapsulation 
class Customer {
    private String customerId;
    private String name;
    private String address;
    private String phone;
    private String email;
    public Customer(String customerId) {
        this.customerId = customerId;
    }
    // Getters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    // Setters with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }
    public void setAddress(String address) {
        if (address !=null &&!address.trim().isEmpty()) {
            this.address = address;
        }
    }
    public void setPhone(String phone) {
        if (phone !=null && phone.matches("\\d+")) {
            this.phone = phone;
        }
    }
    public void setEmail(String email) {
        if (email != null && email.contains("@gmail.com")) {
            this.email = email;
        }
    }
    public String toString() {
        return customerId + " | " + name + " | " + phone + " | " + email;
    }
}
// Rental class
class Rental {
    private String rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    public Rental(String rentalId, Customer customer, Vehicle vehicle, int days) {
        this.rentalId=rentalId;
        this.customer=customer;
        this.vehicle=vehicle;
        this.days=days;
    }
    public int getTotalRent() {
        return vehicle.calculateRent(days);
    }
    public String generateReceipt() {
        String receipt = "==========Car Rental Receipt==========\n";
        receipt += "Rental ID: " + rentalId + "\n";
        receipt += "Customer ID: " + customer.getCustomerId() + "\n";
        receipt += "Name: " + customer.getName()+"\n";
        receipt += "Phone: " + customer.getPhone()+"\n";
        receipt += "-----------------------------\n";
        receipt += "Email: " + customer.getEmail()+ "\n";
        receipt += "Vehicle: " + vehicle.getName()+ "\n";
        receipt += "Vehicle ID: " + vehicle.getVehicleId()+"\n";
        receipt += "Type: " + vehicle.getVehicleType() + "\n";
        receipt += "Daily Rate: " + vehicle.getDailyRate() + " Rs\n";
        receipt += "Days: " + days + "\n";
        receipt += "--------------------\n";
        receipt += "Total Rent: " + getTotalRent() + " rupees\n";
        return receipt;
    }
    public String getRentalId() { return rentalId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public int getDays() { return days; }
}
// Database Manager - handles all Cerate Read  Upate Delete operations
class RentalDatabase {
    private Customer[] customers;
    private Rental[] rentals;
    private int customerCount;
    private int rentalCount;
    private int customerCounter;
    private int rentalCounter;
    public RentalDatabase() {
        customers = new Customer[100];
        rentals = new Rental[100];
        customerCount = 0;
        rentalCount = 0;
        customerCounter = 1;
        rentalCounter = 1;
    }
    // Create Add customer
    public String addCustomer(Customer customer) {
        if (customerCount < customers.length) {
            customers[customerCount++] = customer;
            return customer.getCustomerId();
        }
        return null;
    }
    // Read Search customer by ID.
    public Customer searchCustomer(String customerId) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerId().equals(customerId)) {
                return customers[i];
            }
        }
        return null;
    }
    // READ - Search customer by name
    public Customer searchCustomerByName(String name) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getName().equalsIgnoreCase(name)) {
                return customers[i];
            }
        }
        return null;
    }
    // Update customer
    public boolean updateCustomer(String customerId, String name, String address, String phone, String email) {
        Customer customer = searchCustomer(customerId);
        if (customer != null) {
            customer.setName(name);
            customer.setAddress(address);
            customer.setPhone(phone);
            customer.setEmail(email);
            return true;
        }
        return false;
    }

    // Delete customer
    public boolean deleteCustomer(String customerId) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerId().equals(customerId)) {
                for (int j = i; j < customerCount - 1; j++) {
                    customers[j] = customers[j + 1];
                }
                customers[--customerCount] = null;
                return true;
            }
        }
        return false;
    }
    // D Get all customers as string
    public String getAllCustomersText() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < customerCount; i++) {
            sb.append(customers[i].toString()).append("\n");
        }
        return sb.toString();
    }
    // Add rental
    public void addRental(Rental rental) {
        if (rentalCount < rentals.length) {
            rentals[rentalCount++] = rental;
        }
    }
    public String generateCustomerId() {
        return "No-" + String.format("%03d", customerCounter++);
    }
    public String generateRentalId() {
        return "Rent-" + String.format("%03d", rentalCounter++);
    }
    public int getCustomerCount() {
        return customerCount;
    }
}
//          GUI
  class CarRentalSystem {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JFrame frame;
    private RentalDatabase database;
    private Customer currentCustomer;
    private Vehicle selectedVehicle;
    private int rentalDays;
    //Components
    private JTextField nameField, addressField, phoneField, emailField;
    private JTextField daysField;
    private JLabel rentLabel;
    private JTextArea receiptArea, displayArea;
    private ButtonGroup carGroup;
    private JRadioButton civicBtn, mehranBtn, corollaBtn, audiBtn, altoBtn;
    // Search and Update fields
    private JTextField searchField;
    private JTextArea searchResultArea;
    private JTextField updateIdField;
    private JTextField updateNameField, updateAddressField, updatePhoneField, updateEmailField;
    public CarRentalSystem() {
        database = new RentalDatabase();
        frame = new JFrame("Car Rental Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.add(createMainMenu(), "MainMenu");
        cardPanel.add(createAddCustomerPanel(), "AddCustomer");
        cardPanel.add(createSearchPanel(), "Search");
        cardPanel.add(createUpdatePanel(), "Update");
        cardPanel.add(createDeletePanel(), "Delete");
        cardPanel.add(createDisplayPanel(), "Display");
        cardPanel.add(createSelectCarPanel(), "SelectCar");
        cardPanel.add(createDaysPanel(), "Days");
        cardPanel.add(createReceiptPanel(), "Receipt");
        frame.add(cardPanel);
        cardLayout.show(cardPanel, "MainMenu");
        frame.setVisible(true);
    }

    private JPanel createMainMenu() {
        JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        JLabel heading = new JLabel("Car Rental Management System", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        JButton addBtn = new JButton("Add Customer & Rent Car");
        JButton searchBtn = new JButton("Search Customer");
        JButton updateBtn = new JButton("Update Customer");
        JButton deleteBtn = new JButton("Delete Customer");
        JButton displayBtn = new JButton("Display All Customers");
        JButton exitBtn = new JButton("Exit");
        panel.add(heading);
        panel.add(addBtn);
        panel.add(searchBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(displayBtn);
        panel.add(exitBtn);
        addBtn.addActionListener(e -> cardLayout.show(cardPanel, "AddCustomer"));
        searchBtn.addActionListener(e -> {
            searchField.setText("");
            searchResultArea.setText("");
            cardLayout.show(cardPanel, "Search");
        });
        updateBtn.addActionListener(e -> cardLayout.show(cardPanel, "Update"));
        deleteBtn.addActionListener(e -> cardLayout.show(cardPanel, "Delete"));
        displayBtn.addActionListener(e -> {
            displayAllCustomers();
            cardLayout.show(cardPanel, "Display");
        });
        exitBtn.addActionListener(e -> System.exit(0));
        return panel;
    }
    private JPanel createAddCustomerPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        JLabel title = new JLabel("Add New Customer", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        nameField = new JTextField();
        addressField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        JButton nextBtn = new JButton("Next");
        JButton backBtn = new JButton("Back");
        panel.add(title);
        panel.add(new JLabel());
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(backBtn);
        panel.add(nextBtn);
        nextBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String address = addressField.getText().trim();
                String phone = phoneField.getText().trim();
                String email = emailField.getText().trim();
                if (name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                    throw new IllegalArgumentException("All fields are required!");
                }
                if (!phone.matches("\\d+")) {
                    throw new IllegalArgumentException("Phone must contain only digits!");
                }
                if (!email.contains("@") || !email.contains(".")) {
                    throw new IllegalArgumentException("Invalid email format!");
                }
                String customerId = database.generateCustomerId();
                currentCustomer = new Customer(customerId);
                currentCustomer.setName(name);
                currentCustomer.setAddress(address);
                currentCustomer.setPhone(phone);
                currentCustomer.setEmail(email);
                database.addCustomer(currentCustomer);
                JOptionPane.showMessageDialog(frame, "Customer added successfully!\nCustomer ID: " + customerId);
                cardLayout.show(cardPanel, "SelectCar");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MainMenu"));
        return panel;
    }
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        JLabel title = new JLabel("Search Customer", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        JPanel searchPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        searchField = new JTextField();
        JButton searchIdBtn = new JButton("Search by ID");
        JButton searchNameBtn = new JButton("Search by Name");
        searchPanel.add(new JLabel("Enter Customer ID or Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchIdBtn);
        searchPanel.add(searchNameBtn);
        searchResultArea = new JTextArea();
        searchResultArea.setEditable(false);
        searchResultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton backBtn = new JButton("Back to Menu");

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(searchResultArea), BorderLayout.CENTER);

        panel.add(title, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        searchIdBtn.addActionListener(e -> {
            try {
                String id = searchField.getText().trim();
                if (id.isEmpty()) {
                    throw new IllegalArgumentException("Please enter Customer ID!");
                }

                Customer customer = database.searchCustomer(id);
                if (customer != null) {
                    searchResultArea.setText("Customer Found!\n\n" +
                            "Customer ID: " + customer.getCustomerId() + "\n" +
                            "Name: " + customer.getName() + "\n" +
                            "Address: " + customer.getAddress() + "\n" +
                            "Phone: " + customer.getPhone() + "\n" +
                            "Email: " + customer.getEmail());
                } else {
                    searchResultArea.setText("Customer not found!");
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        searchNameBtn.addActionListener(e -> {
            try {
                String name = searchField.getText().trim();
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Please enter Customer Name!");
                }

                Customer customer = database.searchCustomerByName(name);
                if (customer != null) {
                    searchResultArea.setText("Customer Found!\n\n" +
                            "Customer ID: " + customer.getCustomerId() + "\n" +
                            "Name: " + customer.getName() + "\n" +
                            "Address: " + customer.getAddress() + "\n" +
                            "Phone: " + customer.getPhone() + "\n" +
                            "Email: " + customer.getEmail());
                } else {
                    searchResultArea.setText("Customer not found!");
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MainMenu"));

        return panel;
    }

    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Update Customer", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        updateIdField = new JTextField();
        updateNameField = new JTextField();
        updateAddressField = new JTextField();
        updatePhoneField = new JTextField();
        updateEmailField = new JTextField();

        JButton loadBtn = new JButton("Load Customer");
        JButton updateBtn = new JButton("Update");
        JButton backBtn = new JButton("Back");

        panel.add(title);
        panel.add(new JLabel());
        panel.add(new JLabel("Customer ID:"));
        panel.add(updateIdField);
        panel.add(new JLabel());
        panel.add(loadBtn);
        panel.add(new JLabel("Name:"));
        panel.add(updateNameField);
        panel.add(new JLabel("Address:"));
        panel.add(updateAddressField);
        panel.add(new JLabel("Phone:"));
        panel.add(updatePhoneField);
        panel.add(new JLabel("Email:"));
        panel.add(updateEmailField);
        panel.add(backBtn);
        panel.add(updateBtn);

        loadBtn.addActionListener(e -> {
            try {
                String id = updateIdField.getText().trim();
                if (id.isEmpty()) {
                    throw new IllegalArgumentException("Please enter Customer ID!");
                }

                Customer customer = database.searchCustomer(id);
                if (customer != null) {
                    updateNameField.setText(customer.getName());
                    updateAddressField.setText(customer.getAddress());
                    updatePhoneField.setText(customer.getPhone());
                    updateEmailField.setText(customer.getEmail());
                    JOptionPane.showMessageDialog(frame, "Customer loaded successfully!");
                } else {
                    throw new IllegalArgumentException("Customer not found!");
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        updateBtn.addActionListener(e -> {
            try {
                String id = updateIdField.getText().trim();
                String name = updateNameField.getText().trim();
                String address = updateAddressField.getText().trim();
                String phone = updatePhoneField.getText().trim();
                String email = updateEmailField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                    throw new IllegalArgumentException("All fields are required!");
                }

                if (!phone.matches("\\d+")) {
                    throw new IllegalArgumentException("Phone must contain only digits!");
                }

                if (!email.contains("@")) {
                    throw new IllegalArgumentException("Invalid email format!");
                }

                boolean updated = database.updateCustomer(id, name, address, phone, email);
                if (updated) {
                    JOptionPane.showMessageDialog(frame, "Customer updated successfully!");
                    updateIdField.setText("");
                    updateNameField.setText("");
                    updateAddressField.setText("");
                    updatePhoneField.setText("");
                    updateEmailField.setText("");
                } else {
                    throw new IllegalArgumentException("Customer not found!");
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MainMenu"));

        return panel;
    }

    private JPanel createDeletePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Delete Customer", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel deletePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField deleteField = new JTextField();
        JButton deleteBtn = new JButton("Delete");

        deletePanel.add(new JLabel("Enter Customer ID:"));
        deletePanel.add(deleteField);
        deletePanel.add(new JLabel());
        deletePanel.add(deleteBtn);

        JButton backBtn = new JButton("Back to Menu");

        panel.add(title, BorderLayout.NORTH);
        panel.add(deletePanel, BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        deleteBtn.addActionListener(e -> {
            try {
                String id = deleteField.getText().trim();
                if (id.isEmpty()) {
                    throw new IllegalArgumentException("Please enter Customer ID!");
                }

                int confirm = JOptionPane.showConfirmDialog(frame,
                        "Are you sure you want to delete this customer?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    boolean deleted = database.deleteCustomer(id);
                    if (deleted) {
                        JOptionPane.showMessageDialog(frame, "Customer deleted successfully!");
                        deleteField.setText("");
                    } else {
                        throw new IllegalArgumentException("Customer not found!");
                    }
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MainMenu"));

        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("All Customers", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton backBtn = new JButton("Back to Menu");

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> cardLayout.show(cardPanel, "MainMenu"));

        return panel;
    }

    private void displayAllCustomers() {
        if (database.getCustomerCount() == 0) {
            displayArea.setText("No customers found!");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Total Customers: ").append(database.getCustomerCount()).append("\n\n");
            sb.append(database.getAllCustomersText());
            displayArea.setText(sb.toString());
        }
    }

    private JPanel createSelectCarPanel() {
        JPanel panel = new JPanel(new GridLayout(8, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Select Car", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        civicBtn = new JRadioButton("Civic - 2000 Rs/day");
        mehranBtn = new JRadioButton("Mehran - 1500 Rs/day");
        corollaBtn = new JRadioButton("Corolla - 2500 Rs/day");
        audiBtn = new JRadioButton("Audi - 4000 Rs/day");
        altoBtn = new JRadioButton("Alto - 1200 Rs/day");

        carGroup = new ButtonGroup();
        carGroup.add(civicBtn);
        carGroup.add(mehranBtn);
        carGroup.add(corollaBtn);
        carGroup.add(audiBtn);
        carGroup.add(altoBtn);

        JButton nextBtn = new JButton("Next");

        panel.add(title);
        panel.add(civicBtn);
        panel.add(mehranBtn);
        panel.add(corollaBtn);
        panel.add(audiBtn);
        panel.add(altoBtn);
        panel.add(nextBtn);

        nextBtn.addActionListener(e -> {
            try {
                if (!civicBtn.isSelected() && !mehranBtn.isSelected() && !corollaBtn.isSelected()
                        && !audiBtn.isSelected() && !altoBtn.isSelected()) {
                    throw new IllegalArgumentException("Please select a car!");
                }

                String vehicleId = "VEH" + System.currentTimeMillis();

                if (civicBtn.isSelected()) selectedVehicle = new Civic(vehicleId);
                else if (mehranBtn.isSelected()) selectedVehicle = new Mehran(vehicleId);
                else if (corollaBtn.isSelected()) selectedVehicle = new Corolla(vehicleId);
                else if (audiBtn.isSelected()) selectedVehicle = new Audi(vehicleId);
                else if (altoBtn.isSelected()) selectedVehicle = new Alto(vehicleId);

                cardLayout.show(cardPanel, "Days");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel createDaysPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Rental Details", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        daysField = new JTextField();
        rentLabel = new JLabel("", SwingConstants.CENTER);

        JButton calcBtn = new JButton("Calculate Rent");
        JButton nextBtn = new JButton("Generate Receipt");

        panel.add(title);
        panel.add(new JLabel("Enter Days:"));
        panel.add(daysField);
        panel.add(calcBtn);
        panel.add(rentLabel);
        panel.add(nextBtn);

        calcBtn.addActionListener(e -> {
            try {
                String daysText = daysField.getText().trim();

                if (daysText.isEmpty()) {
                    throw new IllegalArgumentException("Please enter number of days!");
                }

                rentalDays = Integer.parseInt(daysText);

                if (rentalDays <= 0) {
                    throw new IllegalArgumentException("Days must be greater than 0!");
                }

                if (rentalDays > 365) {
                    throw new IllegalArgumentException("Maximum rental period is 365 days!");
                }

                int rent = selectedVehicle.calculateRent(rentalDays);
                rentLabel.setText("Total: " + rent + " rupees");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        nextBtn.addActionListener(e -> {
            try {
                if (rentLabel.getText().isEmpty()) {
                    throw new IllegalArgumentException("Please calculate rent first!");
                }

                displayReceipt();
                cardLayout.show(cardPanel, "Receipt");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel createReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Rental Receipt", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton rentAnotherBtn = new JButton("Rent Another Car");
        JButton finishBtn = new JButton("Back to Menu");

        btnPanel.add(rentAnotherBtn);
        btnPanel.add(finishBtn);

        panel.add(title, BorderLayout.NORTH);
        panel.add(new JScrollPane(receiptArea), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        rentAnotherBtn.addActionListener(e -> {
            selectedVehicle = null;
            rentalDays = 0;
            carGroup.clearSelection();
            daysField.setText("");
            rentLabel.setText("");
            cardLayout.show(cardPanel, "SelectCar");
        });

        finishBtn.addActionListener(e -> {
            nameField.setText("");
            addressField.setText("");
            phoneField.setText("");
            emailField.setText("");
            cardLayout.show(cardPanel, "MainMenu");
        });

        return panel;
    }

    private void displayReceipt() {
        String rentalId = database.generateRentalId();
        Rental rental = new Rental(rentalId, currentCustomer, selectedVehicle, rentalDays);
        database.addRental(rental);
        receiptArea.setText(rental.generateReceipt());
    }

    public static void main(String[] args) {

        CarRentalSystem f=new CarRentalSystem();
    }
}