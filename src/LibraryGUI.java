import models.Book;
import services.Library;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LibraryGUI {
    private JFrame frame;
    private JTextField titleField, authorField, idField;
    private JTextArea displayArea;
    private Library library;

    public LibraryGUI() {
        library = new Library(); // Use your existing logic

        frame = new JFrame("Library Management System");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel titleLabel = new JLabel("Title:");
        titleField = new JTextField(20);

        JLabel authorLabel = new JLabel("Author:");
        authorField = new JTextField(20);

        JLabel idLabel = new JLabel("Book ID:");
        idField = new JTextField(10);

        JButton addButton = new JButton("Add Book");
        JButton searchButton = new JButton("Search Book");
        JButton borrowButton = new JButton("Borrow Book");
        JButton returnButton = new JButton("Return Book");

        displayArea = new JTextArea(20, 40);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Add listeners
        addButton.addActionListener(e -> {
            String title = titleField.getText();
            String author = authorField.getText();
            int id = Integer.parseInt(idField.getText());
            Book book = new Book(title, author, id);
            library.addBook(book);
            displayArea.append("Added: " + book + "\n");
        });

        searchButton.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            Book book = library.searchBook(id);
            if (book != null)
                displayArea.append("Found: " + book + "\n");
            else
                displayArea.append("Book not found\n");
        });

        borrowButton.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            library.borrowBook(id);
        });

        returnButton.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            library.returnBook(id);
        });

        // Add components to frame
        frame.add(titleLabel); frame.add(titleField);
        frame.add(authorLabel); frame.add(authorField);
        frame.add(idLabel); frame.add(idField);
        frame.add(addButton);
        frame.add(searchButton);
        frame.add(borrowButton);
        frame.add(returnButton);
        frame.add(scrollPane);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new LibraryGUI();
    }
}