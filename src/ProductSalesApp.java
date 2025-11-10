import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class ProductSalesApp extends JFrame {

    private JTextArea outputArea;
    private JLabel yearsLabel;
    private JButton loadButton, saveButton;
    private final int SALES_LIMIT = 500;
    private ArrayList<int[][]> allProductSales;

    public ProductSalesApp() {
        setTitle("Product Sales Application");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        allProductSales = new ArrayList<>();

        // Output area
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setBorder(BorderFactory.createTitledBorder("Product Sales Report"));
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        loadButton = new JButton("Load Product Data");
        saveButton = new JButton("Save Report");
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);


        JPanel infoPanel = new JPanel();
        yearsLabel = new JLabel("Years Processed: 2");
        infoPanel.add(yearsLabel);

        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(infoPanel, BorderLayout.SOUTH);

        // Load button action
        loadButton.addActionListener(e -> loadProductData());

        // Save button action
        saveButton.addActionListener(e -> saveProductData());
    }

    private void loadProductData() {

        String input = "300,250,150;200,700,600";

        try {
            String[] rows = input.split(";");
            int[][] salesData = new int[rows.length][];
            for (int i = 0; i < rows.length; i++) {
                String[] cols = rows[i].split(",");
                salesData[i] = new int[cols.length];
                for (int j = 0; j < cols.length; j++) {
                    salesData[i][j] = Integer.parseInt(cols[j].trim());
                }
            }

            allProductSales.clear();
            allProductSales.add(salesData);
            updateDisplay();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading default data.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    //chatgpt was used to reference and brainstorm
    private void saveProductData() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (PrintWriter writer = new PrintWriter(file)) {
                writer.print(outputArea.getText());
                JOptionPane.showMessageDialog(this, "Report saved successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving report.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    //chatgpt was used to refernce and brainstorm
    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        int yearsProcessed = 2;

        for (int index = 0; index < allProductSales.size(); index++) {
            int[][] salesData = allProductSales.get(index);
            ProductSales product = new ProductSales(salesData, SALES_LIMIT);

            yearsProcessed += product.GetProductProcessed();

            sb.append("Product ").append(index + 1).append(" Sales Report\n");
            sb.append("-------------------------\n");
            sb.append("Total Sales: ").append(product.GetTotalSales()).append("\n");
            sb.append("Average Sales: ").append(product.GetAverageSales()).append("\n");
            sb.append("Sales Over Limit (").append(SALES_LIMIT).append("): ").append(product.GetSalesOverLimit()).append("\n");
            sb.append("Sales Under Limit (").append(SALES_LIMIT).append("): ").append(product.GetSalesUnderLimit()).append("\n\n");
        }

        outputArea.setText(sb.toString());
        yearsLabel.setText("Years Processed: " + yearsProcessed);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductSalesApp().setVisible(true));
    }
}