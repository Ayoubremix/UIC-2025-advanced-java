package src;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GestionPersonnesGUI {

    public JFrame frame;
    public JLabel nomLabel;
    public JTextField nom;
    public JLabel ageLabel;
    public JTextField age;
    public JScrollPane sp;
    public JTable table;
    public JButton btnAdd; 
    public JButton btnDel;

    public GestionPersonnesGUI() {
        frame = new JFrame("Personne manager (Swing)");

        nomLabel = new JLabel("Nom");
        nom = new JTextField();
        nomLabel.setBounds(50, 10, 300, 30);
        nom.setBounds(50, 40, 150, 20);
        frame.add(nomLabel);
        frame.add(nom);

        ageLabel = new JLabel("Age");
        age = new JTextField();
        ageLabel.setBounds(50, 80, 300, 30);
        age.setBounds(50, 110, 150, 20);
        frame.add(ageLabel);
        frame.add(age);

        String[] columns = {"Nom", "Age"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setBounds(50, 200, 400, 300);
        sp = new JScrollPane(table);
        sp.setBounds(50, 200, 400, 300);
        frame.add(sp);


        btnAdd = new JButton("Ajouter");
        btnAdd.setBounds(50, 150, 200, 30);
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String n = nom.getText();
                String a = age.getText();
                if (n.equals("") || a.equals("")) {
                    JOptionPane.showMessageDialog(frame, "Remplir tous les champs");
                    return;
                }
                try {
                    int ag = Integer.parseInt(a);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Age doit etre un nombre");
                    return;
                }
                String[] row = { n, a };
                ((DefaultTableModel)table.getModel()).addRow(row);
                nom.setText("");
                age.setText("");
            }
        });
            frame.add(btnAdd);

        btnDel = new JButton("Supprimer");
        btnDel.setBounds(260, 150, 200, 30);
        btnDel.setEnabled(false);
        btnDel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int r = table.getSelectedRow();
                if (r >= 0) {
                    ((DefaultTableModel)table.getModel()).removeRow(r);
                    btnDel.setEnabled(false);
                }
            }
        });
        frame.add(btnDel);

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                btnDel.setEnabled(true);
            } else {
                btnDel.setEnabled(false);
            }
        });
    }

    public void run(String[] args) {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        GestionPersonnesGUI app = new GestionPersonnesGUI();
        app.run(args);
    }
}
