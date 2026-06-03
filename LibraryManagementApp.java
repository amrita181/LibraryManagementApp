import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibraryManagementApp extends JFrame {

    private DefaultTableModel bookModel;
    private JTable bookTable;

    public LibraryManagementApp() {

        setTitle("Library Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Dashboard", createDashboardPanel());
        tabbedPane.addTab("Books", createBooksPanel());

        add(tabbedPane);
    }

    private JPanel createDashboardPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 3, 10, 10));

        panel.add(createCard("Total Books", "10"));
        panel.add(createCard("Available", "8"));
        panel.add(createCard("Members", "5"));
        panel.add(createCard("Borrowed", "2"));
        panel.add(createCard("Overdue", "0"));
        panel.add(createCard("Returns Today", "1"));

        return panel;
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new BorderLayout());

        card.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));

        JLabel t = new JLabel(title, SwingConstants.CENTER);
        JLabel v = new JLabel(value, SwingConstants.CENTER);

        v.setFont(new Font("Arial", Font.BOLD, 22));

        card.add(t, BorderLayout.NORTH);
        card.add(v, BorderLayout.CENTER);

        return card;
    }

    private JPanel createBooksPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();

        JTextField titleField = new JTextField(12);
        JTextField authorField = new JTextField(12);

        JButton addButton = new JButton("Add Book");
        JButton deleteButton = new JButton("Delete Selected");

        topPanel.add(new JLabel("Title"));
        topPanel.add(titleField);

        topPanel.add(new JLabel("Author"));
        topPanel.add(authorField);

        topPanel.add(addButton);
        topPanel.add(deleteButton);

        panel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Title",
                "Author"
        };

        bookModel = new DefaultTableModel(columns, 0);

        bookModel.addRow(new Object[]{
                1,
                "Java Programming",
                "James Gosling"
        });

        bookModel.addRow(new Object[]{
                2,
                "Data Structures",
                "Mark Allen"
        });

        bookTable = new JTable(bookModel);

        panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        addButton.addActionListener(e -> {

            String title = titleField.getText().trim();
            String author = authorField.getText().trim();

            if(title.isEmpty() || author.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter title and author"
                );

                return;
            }

            int id = bookModel.getRowCount() + 1;

            bookModel.addRow(new Object[]{
                    id,
                    title,
                    author
            });

            titleField.setText("");
            authorField.setText("");
        });

        deleteButton.addActionListener(e -> {

            int row = bookTable.getSelectedRow();

            if(row >= 0) {

                bookModel.removeRow(row);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a row first"
                );
            }
        });

        return panel;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LibraryManagementApp().setVisible(true);
        });
    }
}
