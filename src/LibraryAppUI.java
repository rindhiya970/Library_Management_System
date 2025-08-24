import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import models.Book;
import services.Library;

public class LibraryAppUI {
    private Library library;

    public LibraryAppUI() {
        library = new Library();

        // Sample books
        library.addBook(new Book("Harry Potter", "J.K. Rowling", 101));
        library.addBook(new Book("Atomic Habits", "James Clear", 102));
        library.addBook(new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 103));

        JFrame frame = new JFrame("Library Management UI");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Components
        JTextArea displayArea = new JTextArea();
        displayArea.setEditable(false);

        JTextField bookIdField = new JTextField(10);
        JButton borrowButton = new JButton("Borrow Book");
        JButton viewButton = new JButton("View Books");

        // Panel for input
        // Panel for input
        JPanel panel = new JPanel();
        panel.add(new JLabel("Enter Book ID:"));
        panel.add(bookIdField);
        panel.add(borrowButton);
        panel.add(viewButton);

        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Action Listeners
        borrowButton.addActionListener(e -> {
            int id = Integer.parseInt(bookIdField.getText());
            Book b = library.searchBook(id);
            if (b != null && b.isAvailable()) {
                b.setAvailable(false);
                displayArea.append("You borrowed: " + b.getTitle() + "\n");
            } else if (b != null) {
                displayArea.append("Book not available\n");
            } else {
                displayArea.append("Book not found\n");
            }
        });

        viewButton.addActionListener(e -> {
            displayArea.setText(""); // Clear old text
            displayArea.append("Books in Library:\n");
            for (Book b : library.getBooks()) {
                displayArea.append(b.toString() + "\n");
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new LibraryAppUI();
    }
}