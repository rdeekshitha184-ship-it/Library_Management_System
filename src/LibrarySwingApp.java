import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// MODULE 3 - Swing GUI
public class LibrarySwingApp extends JFrame {

    private BookManager manager = new BookManager();
    private JTextField titleField, authorField, priceField, searchField;
    private JTable bookTable;
    private DefaultTableModel tableModel;

    public LibrarySwingApp() {
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // TOP PANEL - Input fields
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Book"));

        inputPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Search:"));
        searchField = new JTextField();
        inputPanel.add(searchField);

        JButton addBtn = new JButton("Add Book");
        JButton searchBtn = new JButton("Search");
        inputPanel.add(addBtn);
        inputPanel.add(searchBtn);

        add(inputPanel, BorderLayout.NORTH);

        // CENTER - Table to show books
        String[] columns = {"ID", "Title", "Author", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);
        add(new JScrollPane(bookTable), BorderLayout.CENTER);

        // BOTTOM - Buttons
        JPanel bottomPanel = new JPanel();
        JButton viewAllBtn = new JButton("View All Books");
        JButton deleteBtn = new JButton("Delete Selected");
        bottomPanel.add(viewAllBtn);
        bottomPanel.add(deleteBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        addBtn.addActionListener(e -> {
            String title = titleField.getText();
            String author = authorField.getText();
            double price = Double.parseDouble(priceField.getText());
            manager.addBook(title, author, price);
            loadBooks();
            titleField.setText("");
            authorField.setText("");
            priceField.setText("");
            JOptionPane.showMessageDialog(this, "Book Added!");
        });

        viewAllBtn.addActionListener(e -> loadBooks());

        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText();
            List<Book> results = manager.searchBook(keyword);
            tableModel.setRowCount(0);
            for (Book b : results) {
                tableModel.addRow(new Object[]{
                    b.getId(), b.getTitle(), b.getAuthor(), b.getPrice()
                });
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = bookTable.getSelectedRow();
            if (row >= 0) {
                int id = (int) tableModel.getValueAt(row, 0);
                manager.deleteBook(id);
                loadBooks();
                JOptionPane.showMessageDialog(this, "Book Deleted!");
            } else {
                JOptionPane.showMessageDialog(this, "Please select a book!");
            }
        });

        loadBooks();
        setVisible(true);
    }

    private void loadBooks() {
        tableModel.setRowCount(0);
        List<Book> books = manager.getAllBooks();
        for (Book b : books) {
            tableModel.addRow(new Object[]{
                b.getId(), b.getTitle(), b.getAuthor(), b.getPrice()
            });
        }
    }

    public static void main(String[] args) {
        new LibrarySwingApp();
    }
}