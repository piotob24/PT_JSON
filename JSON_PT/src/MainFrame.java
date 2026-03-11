import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    private JTextField txtName = new JTextField(15);
    private JTextField txtLastName = new JTextField(15);
    private JTextField txtEmail = new JTextField(15);

    private JLabel lblName = new JLabel();
    private JLabel lblEmail = new JLabel();

    public MainFrame() {
        setTitle("System Profilu Użytkownika");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        initFormPage();
        initPreviewPage();

        add(mainPanel);
        setVisible(true);
    }

    private void initFormPage() {

        JPanel formPage = new JPanel(new BorderLayout());
        formPage.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblFirst = new JLabel("Imię:");
        JLabel lblLast = new JLabel("Nazwisko:");
        JLabel lblEmail = new JLabel("Email:");

        txtName.setPreferredSize(new Dimension(200, 25));
        txtLastName.setPreferredSize(new Dimension(200, 25));
        txtEmail.setPreferredSize(new Dimension(200, 25));

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblFirst, gbc);

        gbc.gridx = 1;
        formPanel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblLast, gbc);

        gbc.gridx = 1;
        formPanel.add(txtLastName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblEmail, gbc);

        gbc.gridx = 1;
        formPanel.add(txtEmail, gbc);

        JButton btnSave = new JButton("Zapisz i Dalej");

        btnSave.addActionListener(e -> {
            UserProfile user = new UserProfile(
                    txtName.getText(),
                    txtLastName.getText(),
                    txtEmail.getText()
            );

            StorageManager.save(user);
            updatePreview();
            cardLayout.show(mainPanel, "PREVIEW");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        buttonPanel.add(btnSave);

        formPage.add(formPanel, BorderLayout.CENTER);
        formPage.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(formPage, "FORM");
    }

    private void initPreviewPage() {

        JPanel previewPage = new JPanel(new BorderLayout());
        previewPage.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        lblName.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblEmail.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblName.setFont(new Font("Arial", Font.PLAIN, 14));
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));

        infoPanel.add(lblName);
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(lblEmail);

        JButton btnBack = new JButton("Powrót do edycji");

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "FORM"));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        buttonPanel.add(btnBack);

        previewPage.add(infoPanel, BorderLayout.CENTER);
        previewPage.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(previewPage, "PREVIEW");
    }

    private void updatePreview() {
        UserProfile loaded = StorageManager.load();
        lblName.setText("Imię i Nazwisko: " + loaded.getFirstName() + " " + loaded.getLastName());
        lblEmail.setText("Email: " + loaded.getEmail());
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
