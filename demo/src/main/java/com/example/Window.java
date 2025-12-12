package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class Window extends JFrame {
    private EtudiantDB db;
    private JTable table;
    private DefaultTableModel tableModel;

    public Window() {
        db = new EtudiantDB();
        setTitle("MINI_PROJET");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Ajouter l'icône de l'application
        
            ImageIcon icon = new ImageIcon("image.png");
            setIconImage(icon.getImage());
        

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem ajouterItem = new JMenuItem("Ajouter Étudiant");
        JMenuItem modifierItem = new JMenuItem("Modifier Étudiant");
        JMenuItem supprimerItem = new JMenuItem("Supprimer Étudiant");
        JMenuItem listeItem = new JMenuItem("Afficher Liste");

        ajouterItem.setBackground(new Color(52, 152, 219));
        modifierItem.setBackground(new Color(41, 128, 185));
        supprimerItem.setBackground(new Color(30, 100, 150));
        listeItem.setBackground(new Color(37, 100, 140));

        menu.add(ajouterItem);
        menu.add(modifierItem);
        menu.add(supprimerItem);
        menu.add(listeItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Table pour afficher les rtudiants
        tableModel = new DefaultTableModel(new String[]{"ID","Nom","Prénom","Note1","Note2","Note3","Note4","Moyenne"},0);
        table = new JTable(tableModel);
        
        
        table.getTableHeader().setReorderingAllowed(false);//on peut modifier l implacmet des champs
        

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);


        ajouterItem.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            showAjouterDialog();
        }
    });

    modifierItem.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            showModifierDialog();
        }
    });

    supprimerItem.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            supprimerEtudiant();
        }
    });

    listeItem.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            afficherListe();
        }
    });



        

        afficherListe(); // affiche liste
    }

    private void showAjouterDialog() {
        JTextField nomField = new JTextField();
        JTextField prenomField = new JTextField();
        JTextField n1 = new JTextField();
        JTextField n2 = new JTextField();
        JTextField n3 = new JTextField();
        JTextField n4 = new JTextField();

        Object[] message = {
            "Nom:", nomField,
            "Prénom:", prenomField,
            "Note 1:", n1,
            "Note 2:", n2,
            "Note 3:", n3,
            "Note 4:", n4
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Ajouter Étudiant", JOptionPane.OK_CANCEL_OPTION);
        if(option == JOptionPane.OK_OPTION) {
            try {
                Etudiant e = new Etudiant(
                    nomField.getText(),
                    prenomField.getText(),
                    Double.parseDouble(n1.getText()),
                    Double.parseDouble(n2.getText()),
                    Double.parseDouble(n3.getText()),
                    Double.parseDouble(n4.getText())
                );
                db.ajouterEtudiant(e);
                afficherListe();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer des notes valides.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showModifierDialog() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Selectionnez un étudiant dans la liste.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(row, 0);
        JTextField nomField = new JTextField((String) tableModel.getValueAt(row,1));
        JTextField prenomField = new JTextField((String) tableModel.getValueAt(row,2));
        JTextField n1 = new JTextField(tableModel.getValueAt(row,3).toString());
        JTextField n2 = new JTextField(tableModel.getValueAt(row,4).toString());
        JTextField n3 = new JTextField(tableModel.getValueAt(row,5).toString());
        JTextField n4 = new JTextField(tableModel.getValueAt(row,6).toString());

        Object[] message = {
            
            "Nom:", nomField,
            "Prénom:", prenomField,
            "Note 1:", n1,
            "Note 2:", n2,
            "Note 3:", n3,
            "Note 4:", n4
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Modifier Étudiant", JOptionPane.OK_CANCEL_OPTION);
        if(option == JOptionPane.OK_OPTION) {
            try {
                Etudiant e = new Etudiant(

                    nomField.getText(),
                    prenomField.getText(),
                    Double.parseDouble(n1.getText()),
                    Double.parseDouble(n2.getText()),
                    Double.parseDouble(n3.getText()),
                    Double.parseDouble(n4.getText())
                );
                e.setId(id);
                db.modifierEtudiant(e);
                afficherListe();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer des notes valides.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerEtudiant() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Sélectionnez un étudiant à supprimer.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row,0);
        int confirm = JOptionPane.showConfirmDialog(this, "Confirmer la suppression ?", "Supprimer", JOptionPane.YES_NO_OPTION);
        if(confirm == JOptionPane.YES_OPTION) {
            db.supprimerEtudiant(id);
            //afficherListe();
        }
    }

    private void afficherListe() {
        tableModel.setRowCount(0);//eviter doublement de donnee
        List<Etudiant> liste = db.getAllEtudiants();
        for(Etudiant e : liste) {
            tableModel.addRow(new Object[]{e.getId(), e.getNom(), e.getPrenom(), e.getNote1(), e.getNote2(), e.getNote3(), e.getNote4(), e.getMoyenne()});
        }
    }
}