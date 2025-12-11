import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;

public class LibraryManagementSystem extends JFrame {

    private JComboBox<String> memberType;
    private JTextField refNo, firstName, lastName, address, postCode, mobileNo;
    private JTextField bookID, bookTitle, author, dateBorrowed, dateDue, daysLoan;
    private JList<String> bookList;
    private JTextArea displayArea;

    private List<String[]> data = new ArrayList<>();
    private final String FILE_NAME = "library_data.txt";

    public LibraryManagementSystem() {

        setTitle("Library Management System");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        Color cream = new Color(255, 228, 181);
        Color btnColor = new Color(210, 180, 140);

        // HEADER
        JLabel header = new JLabel("Library Management System", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 38));
        header.setBounds(0, 0, 1200, 70);
        header.setOpaque(true);
        header.setBackground(cream);
        header.setBorder(border3D());
        add(header);

        // MEMBERSHIP PANEL
        JPanel memberPanel = new JPanel(null);
        memberPanel.setBounds(10, 80, 580, 200);
        memberPanel.setBackground(cream);
        memberPanel.setBorder(BorderFactory.createTitledBorder(border3D(), "Library Membership Info:"));
        add(memberPanel);

        memberType = new JComboBox<>(new String[]{"Student", "Teacher", "Staff"});
        refNo = addText(memberPanel, "Reference No:", 20, 60);
        firstName = addText(memberPanel, "First Name:", 20, 90);
        lastName = addText(memberPanel, "Last Name:", 20, 120);
        address = addText(memberPanel, "Address:", 20, 150);
        postCode = addText(memberPanel, "Post Code:", 300, 60);
        mobileNo = addText(memberPanel, "Mobile No:", 300, 90);

        addLabel(memberPanel, "Member type:", 20, 30);
        memberType.setBounds(140, 30, 150, 23);
        memberPanel.add(memberType);

        // BOOK PANEL
        JPanel bookPanel = new JPanel(null);
        bookPanel.setBounds(600, 80, 580, 200);
        bookPanel.setBackground(cream);
        bookPanel.setBorder(BorderFactory.createTitledBorder(border3D(), "Book Details:"));
        add(bookPanel);

        bookID = addText(bookPanel, "Book ID:", 20, 30);
        bookTitle = addText(bookPanel, "Book Title:", 20, 60);
        author = addText(bookPanel, "Author:", 20, 90);
        dateBorrowed = addText(bookPanel, "Date Borrowed:", 20, 120);
        dateDue = addText(bookPanel, "Date Due:", 20, 150);
        daysLoan = addText(bookPanel, "Days in Loan:", 20, 180);

        JLabel listLabel = new JLabel("Book List:");
        listLabel.setBounds(300, 30, 100, 20);
        bookPanel.add(listLabel);

        bookList = new JList<>(new String[]{"C", "C++", "Java", "Python", "PHP",
                "Java Script", "MySQL", "Data Structure", "Linux", "Operating System"});
        JScrollPane listScroll = new JScrollPane(bookList);
        listScroll.setBounds(380, 30, 180, 140);
        bookPanel.add(listScroll);

        // DISPLAY AREA (Clickable)
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 16));
        displayArea.setEditable(false);

        JScrollPane displayScroll = new JScrollPane(displayArea);
        displayScroll.setBounds(10, 290, 1170, 260);
        displayScroll.setBorder(border3D());
        add(displayScroll);

        // Detect selected line from displayArea
        displayArea.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int line = displayArea.getDocument().getDefaultRootElement()
                        .getElementIndex(displayArea.getCaretPosition());
                if (line < data.size()) {
                    loadRecordIntoFields(data.get(line));
                }
            }
        });

        // BUTTONS
        String[] btnNames = {"SAVE", "DISPLAY", "RESET", "UPDATE", "SEARCH", "DELETE", "EXIT"};
        int x = 10;

        for (String name : btnNames) {
            JButton btn = new JButton(name);
            btn.setBounds(x, 560, 160, 40);
            btn.setBackground(btnColor);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            add(btn);

            switch (name) {
                case "SAVE" -> btn.addActionListener(e -> { saveData(); saveToFile(); });
                case "DISPLAY" -> btn.addActionListener(e -> displayData());
                case "RESET" -> btn.addActionListener(e -> resetFields());
                case "UPDATE" -> btn.addActionListener(e -> updateRecord());
                case "SEARCH" -> btn.addActionListener(e -> searchAndFill());
                case "DELETE" -> btn.addActionListener(e -> improvedDelete());
                case "EXIT" -> btn.addActionListener(e -> System.exit(0));
            }
            x += 170;
        }

        loadFromFile();
        displayData();
        setVisible(true);
    }

    //------------------- UI HELPERS -----------------------

    private JTextField addText(JPanel p, String label, int x, int y) {
        addLabel(p, label, x, y);
        JTextField t = new JTextField();
        t.setBounds(x + 120, y, 150, 23);
        p.add(t);
        return t;
    }

    private void addLabel(JPanel p, String txt, int x, int y) {
        JLabel l = new JLabel(txt);
        l.setBounds(x, y, 120, 23);
        p.add(l);
    }

    private Border border3D() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createLoweredBevelBorder());
    }

    //------------------- LOADING SELECTED RECORD -----------------------

    private void loadRecordIntoFields(String[] row) {
        memberType.setSelectedItem(row[0]);
        refNo.setText(row[1]);
        firstName.setText(row[2]);
        lastName.setText(row[3]);
        bookTitle.setText(row[4]);
        author.setText(row[5]);
        daysLoan.setText(row[6]);
    }

    //------------------- SAVE -----------------------

    private void saveData() {
        data.add(new String[]{
                memberType.getSelectedItem().toString(), refNo.getText(),
                firstName.getText(), lastName.getText(),
                bookTitle.getText(), author.getText(), daysLoan.getText()
        });
        JOptionPane.showMessageDialog(this, "Saved Successfully!");
    }

    //------------------- DISPLAY -----------------------

    private void displayData() {
        displayArea.setText("");
        for (String[] row : data)
            displayArea.append(String.join(" | ", row) + "\n");
    }

    //------------------- RESET -----------------------

    private void resetFields() {
        memberType.setSelectedIndex(0);
        refNo.setText(""); firstName.setText(""); lastName.setText("");
        address.setText(""); postCode.setText(""); mobileNo.setText("");
        bookID.setText(""); bookTitle.setText(""); author.setText("");
        dateBorrowed.setText(""); dateDue.setText(""); daysLoan.setText("");
        displayArea.setText("");
    }

    //------------------- SEARCH + AUTOFILL -----------------------

    private void searchAndFill() {
        String key = refNo.getText();

        for (String[] row : data) {
            if (row[1].equals(key)) {
                loadRecordIntoFields(row);
                JOptionPane.showMessageDialog(this, "Record Found!");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Not Found!");
    }

    //------------------- UPDATE -----------------------

    private void updateRecord() {
        String key = refNo.getText();
        for (String[] row : data) {
            if (row[1].equals(key)) {
                row[0] = memberType.getSelectedItem().toString();
                row[2] = firstName.getText();
                row[3] = lastName.getText();
                row[4] = bookTitle.getText();
                row[5] = author.getText();
                row[6] = daysLoan.getText();
                saveToFile();
                displayData();
                JOptionPane.showMessageDialog(this, "Record Updated!");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Record Not Found!");
    }

    //------------------- IMPROVED DELETE -----------------------

    private void improvedDelete() {

        // 1. Check if a record is selected in displayArea
        int selectedLine = displayArea.getDocument()
                .getDefaultRootElement()
                .getElementIndex(displayArea.getCaretPosition());

        if (selectedLine < data.size()) {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete selected record?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                data.remove(selectedLine);
                saveToFile();
                displayData();
                JOptionPane.showMessageDialog(this, "Record Deleted!");
            }
            return;
        }

        // 2. If nothing selected → delete using Reference No
        String key = refNo.getText();

        for (String[] row : data) {
            if (row[1].equals(key)) {

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Delete record with Ref No: " + key + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    data.remove(row);
                    saveToFile();
                    displayData();
                    JOptionPane.showMessageDialog(this, "Record Deleted!");
                }
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Record Not Found!");
    }

    //------------------- SAVE TO FILE -----------------------

    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String[] row : data) {
                bw.write(String.join(",", row));
                bw.newLine();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //------------------- LOAD FROM FILE -----------------------

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    //------------------- MAIN -----------------------

    public static void main(String[] args) {
        new LibraryManagementSystem();
    }
}


