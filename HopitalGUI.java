import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Classe principale publique
public class HopitalGUI {

    public static void main(String[] args) {
        new MenuPrincipal().setVisible(true);
    }
}

// ---------------- MENU PRINCIPAL ----------------
class MenuPrincipal extends JFrame {
    public MenuPrincipal() {
        setTitle("Menu Principal - Mini Hôpital");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel avec 7 boutons
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));

        JButton btnPatient = new JButton("Formulaire Patient");
        JButton btnMedecin = new JButton("Formulaire Médecin");
        JButton btnConsultation = new JButton("Formulaire Consultation");
        JButton btnPaiement = new JButton("Formulaire Paiement");
        JButton btnFacture = new JButton("Formulaire Facture");
        JButton btnCarnet = new JButton("Formulaire Carnet de Soins");
        JButton btnEcheance = new JButton("Formulaire Échéance");

        panel.add(btnPatient);
        panel.add(btnMedecin);
        panel.add(btnConsultation);
        panel.add(btnPaiement);
        panel.add(btnFacture);
        panel.add(btnCarnet);
        panel.add(btnEcheance);

        add(panel);

        // Action des boutons
        btnPatient.addActionListener(e -> new FormPatient().setVisible(true));
        btnMedecin.addActionListener(e -> new FormMedecin().setVisible(true));
        btnConsultation.addActionListener(e -> new FormConsultation().setVisible(true));
        btnPaiement.addActionListener(e -> new FormPaiement().setVisible(true));
        btnFacture.addActionListener(e -> new FormFacture().setVisible(true));
        btnCarnet.addActionListener(e -> new FormCarnetDeSoins().setVisible(true));
        btnEcheance.addActionListener(e -> new FormEcheance().setVisible(true));
    }
}

// ---------------- FORMULAIRE PATIENT ----------------
class FormPatient extends JFrame {
    public FormPatient() {
        setTitle("Formulaire Patient");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel nomLabel = new JLabel("Nom:");
        JTextField nomField = new JTextField(15);
        JLabel prenomLabel = new JLabel("Prénom:");
        JTextField prenomField = new JTextField(15);

        JButton enregistrerBtn = new JButton("Enregistrer");

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.add(nomLabel); panel.add(nomField);
        panel.add(prenomLabel); panel.add(prenomField);
        panel.add(new JLabel()); panel.add(enregistrerBtn);

        add(panel);

        enregistrerBtn.addActionListener(e -> {
            System.out.println("Patient enregistré : " + nomField.getText() + " " + prenomField.getText());
            nomField.setText(""); prenomField.setText("");
        });
    }
}

// ---------------- FORMULAIRE MEDECIN ----------------
class FormMedecin extends JFrame {
    public FormMedecin() {
        setTitle("Formulaire Médecin");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel nomLabel = new JLabel("Nom:");
        JTextField nomField = new JTextField(15);
        JLabel specialiteLabel = new JLabel("Spécialité:");
        JTextField specialiteField = new JTextField(15);

        JButton ajouterBtn = new JButton("Ajouter");

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.add(nomLabel); panel.add(nomField);
        panel.add(specialiteLabel); panel.add(specialiteField);
        panel.add(new JLabel()); panel.add(ajouterBtn);

        add(panel);

        ajouterBtn.addActionListener(e -> {
            System.out.println("Médecin ajouté : " + nomField.getText() + ", " + specialiteField.getText());
            nomField.setText(""); specialiteField.setText("");
        });
    }
}

// ---------------- FORMULAIRE CONSULTATION ----------------
class FormConsultation extends JFrame {
    public FormConsultation() {
        setTitle("Formulaire Consultation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel patientLabel = new JLabel("Patient:");
        JTextField patientField = new JTextField(15);
        JLabel medecinLabel = new JLabel("Médecin:");
        JTextField medecinField = new JTextField(15);
        JLabel motifLabel = new JLabel("Motif:");
        JTextField motifField = new JTextField(15);

        JButton demanderBtn = new JButton("Demander Consultation");

        JPanel panel = new JPanel(new GridLayout(4,2,10,10));
        panel.add(patientLabel); panel.add(patientField);
        panel.add(medecinLabel); panel.add(medecinField);
        panel.add(motifLabel); panel.add(motifField);
        panel.add(new JLabel()); panel.add(demanderBtn);

        add(panel);

        demanderBtn.addActionListener(e -> {
            System.out.println("Consultation demandée : Patient=" + patientField.getText() +
                    ", Médecin=" + medecinField.getText() +
                    ", Motif=" + motifField.getText());
            patientField.setText(""); medecinField.setText(""); motifField.setText("");
        });
    }
}

// ---------------- FORMULAIRE PAIEMENT ----------------
class FormPaiement extends JFrame {
    public FormPaiement() {
        setTitle("Formulaire Paiement");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel montantLabel = new JLabel("Montant:");
        JTextField montantField = new JTextField(10);
        JLabel modeLabel = new JLabel("Mode paiement:");
        JTextField modeField = new JTextField(10);

        JButton payerBtn = new JButton("Effectuer Paiement");

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.add(montantLabel); panel.add(montantField);
        panel.add(modeLabel); panel.add(modeField);
        panel.add(new JLabel()); panel.add(payerBtn);

        add(panel);

        payerBtn.addActionListener(e -> {
            System.out.println("Paiement effectué : " + montantField.getText() + " via " + modeField.getText());
            montantField.setText(""); modeField.setText("");
        });
    }
}

// ---------------- FORMULAIRE FACTURE ----------------
class FormFacture extends JFrame {
    public FormFacture() {
        setTitle("Facture");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea factureArea = new JTextArea();
        factureArea.setText("Facture générée ici...\nPatient: ...\nMontant: ...");
        factureArea.setEditable(false);

        add(new JScrollPane(factureArea));
    }
}

// ---------------- FORMULAIRE CARNET DE SOINS ----------------
class FormCarnetDeSoins extends JFrame {
    public FormCarnetDeSoins() {
        setTitle("Carnet de Soins");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea carnetArea = new JTextArea();
        carnetArea.setText("Historique médical du patient...\nActe: ...\nDate: ...");
        carnetArea.setEditable(false);

        add(new JScrollPane(carnetArea));
    }
}

// ---------------- FORMULAIRE ECHEANCE ----------------
class FormEcheance extends JFrame {
    public FormEcheance() {
        setTitle("Échéance");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel montantLabel = new JLabel("Montant:");
        JTextField montantField = new JTextField(10);
        JLabel dateLabel = new JLabel("Date limite:");
        JTextField dateField = new JTextField(10);

        JButton creerBtn = new JButton("Créer Échéance");

        JPanel panel = new JPanel(new GridLayout(3,2,10,10));
        panel.add(montantLabel); panel.add(montantField);
        panel.add(dateLabel); panel.add(dateField);
        panel.add(new JLabel()); panel.add(creerBtn);

        add(panel);

        creerBtn.addActionListener(e -> {
            System.out.println("Échéance créée : " + montantField.getText() + " avant le " + dateField.getText());
            montantField.setText(""); dateField.setText("");
        });
    }
}
